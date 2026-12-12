package com.fib.ecny.sdk.vm.env;

import com.fib.ecny.sdk.util.RuntimeValues;

public class VmEnvWrapper extends BaseHostEnv {
    RuntimeValues invokeIndex(int i, RuntimeValues runtimeValues) {
        LocalFuncType localFuncType = LocalFuncType.fromFuncIndex(i);
        RuntimeValues result = localFuncType.getFunc().invoke(super.getMemory(),runtimeValues,this.runCtxId,this.vmEnv);
    }
}
