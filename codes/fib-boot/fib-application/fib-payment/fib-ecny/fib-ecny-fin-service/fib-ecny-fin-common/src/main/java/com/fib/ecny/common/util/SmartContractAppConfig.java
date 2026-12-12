package com.fib.ecny.common.util;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "smart.contract")
@RefreshScope
@Data
public class SmartContractAppConfig {
    private String orgId;
    private String orgCode;
    private String dcepEnv;
}
