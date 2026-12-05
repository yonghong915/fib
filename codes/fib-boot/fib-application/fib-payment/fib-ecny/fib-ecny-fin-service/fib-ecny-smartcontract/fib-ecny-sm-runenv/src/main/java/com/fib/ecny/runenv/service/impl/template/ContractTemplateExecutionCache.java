package com.fib.ecny.runenv.service.impl.template;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class ContractTemplateExecutionCache {
    Cache<TemplateCacheKey, ExecutionData> cache = Caffeine.newBuilder().maximumSize(1000)
            .expireAfterWrite(Duration.ofMinutes(5)).build();

    public void invalidate(String templateId, String version) {
        cache.invalidate(new TemplateCacheKey(templateId, version));
    }


    record TemplateCacheKey(String templateId, String version) {
    }

    record ExecutionData() {
    }
}
