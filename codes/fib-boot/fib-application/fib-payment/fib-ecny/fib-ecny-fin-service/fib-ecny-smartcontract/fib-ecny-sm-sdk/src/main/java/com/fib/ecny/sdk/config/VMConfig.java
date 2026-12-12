package com.fib.ecny.sdk.config;

import lombok.Data;

import java.util.ResourceBundle;

@Data
public class VMConfig {
    private int maxCycles;
    public VMConfig(){
        ResourceBundle bundle = ResourceBundle.getBundle("vmConfig");

    }
    public static VMConfig getDefault(VMConfig vmConfig) {
        vmConfig.setMaxCycles(this.vmSDKConfig.getMaxCycles());
        vmConfig.setMaxCycles(ru);
        return vmConfig;
    }
}
