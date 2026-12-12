package com.fib.ecny.message.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "dcep.props")
@Data
public class DcepMessageProperties {
    private String scanBasePackages;
}
