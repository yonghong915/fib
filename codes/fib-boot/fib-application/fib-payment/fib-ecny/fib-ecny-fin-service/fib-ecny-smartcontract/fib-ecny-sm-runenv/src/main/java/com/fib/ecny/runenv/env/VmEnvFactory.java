package com.fib.ecny.runenv.env;

import com.fib.ecny.sdk.VmEnvInterface;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class VmEnvFactory {
    private final Map<String, VmEnvInterface> vmEnvInterfaceMap;

    public VmEnvFactory(Map<String, VmEnvInterface> vmEnvInterfaceMap) {
        this.vmEnvInterfaceMap = vmEnvInterfaceMap;
    }

    public VmEnvInterface getVmEnv(String templateType) {
        String prefix = templateType.replace("Contract", "").toLowerCase();
        String beanName = prefix + "VmEnvImpl";
        VmEnvInterface vmEnvInterface = vmEnvInterfaceMap.get(beanName);
        return vmEnvInterface;
    }
}
