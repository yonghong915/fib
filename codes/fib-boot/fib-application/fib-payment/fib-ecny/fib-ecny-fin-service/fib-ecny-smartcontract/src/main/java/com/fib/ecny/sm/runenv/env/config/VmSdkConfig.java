package com.fib.ecny.sm.runenv.env.config;

import com.fib.ecny.sm.runenv.env.sdk.env.VmSdk;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VmSdkConfig {

    @Bean
    public VmSdk vmSdk() {
        return new VmSdk();
    }
}
