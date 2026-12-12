package com.fib.ecny.common.util;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

@ConfigurationProperties(prefix = "async.pool")
@Data
public class AsyncPoolProperties {
    private PoolProps defaults = new PoolProps();
    private Map<String, PoolProps> pools = new HashMap<>();

    @Data
    class PoolProps {
        private Integer coreSize;
        private Integer maxSize;
        private Integer queueCapacity;
        private Integer keepAliveSeconds;
        RejectPolicy rejectPolicy;
    }

    enum RejectPolicy {
        ABORT() {
            @Override
            RejectedExecutionHandler handler(String poolName) {
                return new ThreadPoolExecutor.AbortPolicy();
            }
        },

        CALLER_RUNS() {
            @Override
            RejectedExecutionHandler handler(String poolName) {
                return new ThreadPoolExecutor.CallerRunsPolicy();
            }
        },
        DISCARD_WARN() {
            @Override
            RejectedExecutionHandler handler(String poolName) {
                return new ThreadPoolExecutor.DiscardPolicy();
            }
        };

        abstract RejectedExecutionHandler handler(String poolName);
    }
}
