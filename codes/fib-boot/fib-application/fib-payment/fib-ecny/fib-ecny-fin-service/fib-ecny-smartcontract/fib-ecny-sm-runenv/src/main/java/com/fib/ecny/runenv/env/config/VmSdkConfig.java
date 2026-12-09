package com.fib.ecny.runenv.env.config;

import com.fib.ecny.sdk.VmSDK;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VmSdkConfig {

    @Bean
    public VmSDK vmSdk() {
        return new VmSDK();
    }
}
