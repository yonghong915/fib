package com.fib.ecny.sdk;

import com.fib.ecny.sdk.config.RunConfig;
import com.fib.ecny.sdk.config.VMConfig;
import com.fib.ecny.sdk.config.VmSDKConfig;
import com.fib.ecny.sdk.entity.Description;
import com.fib.ecny.sdk.exception.VmSdkException;
import com.fib.ecny.sdk.util.CompiledModule;
import com.fib.ecny.sdk.util.ModuleCacheManager;
import com.fib.ecny.sdk.util.RuntimeValues;
import com.fib.ecny.sdk.util.VerifyUtil;
import jdk.jshell.ImportSnippet;

import java.util.Objects;

public class VmSDK {
    private VmSDKConfig vmSDKConfig;

    public void run(String runCtxId, byte[] wasmCode, byte[] description, String sign, String funcName, VmEnvInterface vmEnvImpl) {
        run(runCtxId, wasmCode, description, sign, funcName, vmEnvImpl, null);
    }

    private void run(String runCtxId, byte[] wasmCode, byte[] description, String sign, String funcName, VmEnvInterface vmEnvImpl, RunConfig runConfig) throws VmSdkException {
        VerifyUtil.verifyParams(runCtxId, wasmCode, description, sign, funcName, vmEnvImpl);
        Description desc = VerifyUtil.verifySecurity(wasmCode, description, sign);
        VMConfig vmConfig = this.buildVmConfig(runConfig, desc);
        VM vm = new VM(vmConfig);
        CompiledModule compiledModule = this.compileModuleWithCache(wasmCode, vmConfig, desc);
        this.vmLoadAndLink(vm, runCtxId, vmEnvImpl, desc, compiledModule);
        this.vmRun(vm, funcName);
    }

    private void vmRun(VM vm, String funcName) {
        RuntimeValues runtimeValues = vm.run(funcName, RuntimeValues.empty());
    }

    private void vmLoadAndLink(VM vm, String runCtxId, VmEnvInterface vmEnvImpl, Description desc, CompiledModule compiledModule) {
        ImportsBuilder imports = new ImportsBuilder();
        VmEnvWrapper env = new VmEnvWrapper(runCtxId, vmEnvImpl, desc);
        imports.withResolver(env);
        vmLoadAndLink(compiledModule, imports);
    }

    private void vmLoadAndLink(CompiledModule compiledModule, ImportsBuilder imports) {
        ModuleInstance moduleInstance = buildModuleInstance();
        imports.setRefModule(this.instance);
    }

    private ModuleInstance buildModuleInstance() {
        ModuleInstance instance = new ModuleInstance();
        instance.linkImports(importResolver);
        instance.initFunctions();
        instance.initTables();
        instance.initMemorys();
        instance.initGlobals();
        instance.initExports();
        return instance;
    }

    private CompiledModule compileModuleWithCache(byte[] wasmCode, VMConfig vmConfig, Description desc) {
        ModuleCacheManager cacheManager = ModuleCacheManager.getInstance(this.vmSDKConfig.getMaxCachedNum());
        CompiledModule compiledModule = cacheManager.getCachedModule(desc.getContract().getHash());
        if (Objects.isNull(compiledModule)) {
            compiledModule = compileModule(wasmCode, vmConfig);
        }
        if (this.vmSDKConfig.isCacheEnabled()) {
            cacheManager.setCachedModule(compiledModule, wasmHash);
        }
        return compiledModule;
    }

    private CompiledModule compileModule(byte[] wasmCode, VMConfig vmConfig) {
        CompiledModule compiledModule = VMUtils.prepare(Decoder.of(wasmCode, vmConfig));
        return compiledModule;
    }

    private VMConfig buildVmConfig(RunConfig runConfig, Description desc) {
        VMConfig vmConfig = VMConfig.getDefault(new VMConfig());
        vmConfig.setMaxCycles(runConfig.getMaxCycles());
        if (desc.getVm().getMaxCycles() > runConfig.getMaxCycles()) {
            vmConfig.setMaxCycles(desc.getVm().getMaxCycles());
        }
        return vmConfig;
    }
}
