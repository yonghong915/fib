package com.fib.ecny.sdk;

import com.fib.ecny.sdk.config.VMConfig;
import com.fib.ecny.sdk.util.Externals;
import com.fib.ecny.sdk.util.RuntimeValues;
import lombok.Data;

@Data
public class VM {
    private Integer maxCycles;

    public VM(VMConfig vmConfig) {

    }

    public RuntimeValues run(String funcName, RuntimeValues params) {
        return this.run(funcName, params, null);
    }

    public RuntimeValues run(String funcName, RuntimeValues params, Externals externals) {
        this.instance.invokeExportFunc(funcName,params,externals);
    }
}
