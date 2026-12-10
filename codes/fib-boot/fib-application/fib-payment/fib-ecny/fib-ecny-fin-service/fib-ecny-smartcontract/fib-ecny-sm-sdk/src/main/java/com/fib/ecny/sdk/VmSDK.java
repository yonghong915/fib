package com.fib.ecny.sdk;

import com.fib.ecny.sdk.config.RunConfig;
import com.fib.ecny.sdk.exception.VmSdkException;
import com.fib.ecny.sdk.util.VerifyUtil;

public class VmSDK {

    public void run(String runCtxId, byte[] wasmCode, byte[] description, String sign, String funcName, VmEnvInterface vmEnvImpl) {
        run(runCtxId, wasmCode, description, sign, funcName, vmEnvImpl, null);
    }

    private void run(String runCtxId, byte[] wasmCode, byte[] description, String sign, String funcName, VmEnvInterface vmEnvImpl, RunConfig runConfig) throws VmSdkException {
        VerifyUtil.verifyParams(runCtxId,wasmCode,description,sign,funcName,vmEnvImpl);
        VerifyUtil.verifySecurity(description,sign);
    }
}
