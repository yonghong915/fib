package com.fib.ecny.sdk.vm.runtime.func;

import com.fib.ecny.sdk.util.Externals;
import com.fib.ecny.sdk.util.RuntimeValues;

public class HostFunction {
    RuntimeValues invoke(RuntimeValues params, Externals externals, String funcName) {
        RuntimeValues result = externals.invokeIndex(this.hostFuncIndex, params);
        return result;
    }
}
