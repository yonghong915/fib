package com.fib.ecny.common.util;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@ConfigurationProperties(prefix = "async.pool")
public class AsyncPoolProperties {
    private PoolProps defaults = new PoolProps();
    private Map<String, PoolProps> pools = new HashMap<>();

    @Data
    class PoolProps {
        private Integer corePoolSize;
        private Integer maxPoolSize;
        private Integer queueCapacity;
    }
}
