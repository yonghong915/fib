package com.fib.ecny.sdk.vm.env;

import com.fib.ecny.sdk.VmEnvInterface;
import com.fib.ecny.sdk.exception.VmSdkException;
import com.fib.ecny.sdk.util.RuntimeValues;

public class LocalFunc {
    @FunctionalInterface
    interface Func {
        RuntimeValues invoke(BaseMemory memory, RuntimeValues params, String runCtxId, VmEnvInterface vmEnvImpl) throws VmSdkException;
    }

    static RuntimeValues envGetInputData(BaseMemory memory, RuntimeValues params, String runCtxId, VmEnvInterface vmEnvImpl) throws VmSdkException {
        return RuntimeValues.empty();
    }
}
