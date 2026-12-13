package com.fib.ecny.runenv.service.impl.template;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class ContractTemplateExecutionCache {
    Cache<TemplateCacheKey, ExecutionData> cache = Caffeine.newBuilder().maximumSize(1000)
            .expireAfterWrite(Duration.ofMinutes(5)).build();

    /**
     * 清除指定模板ID+版本的执行缓存
     *
     * @param templateId
     * @param version
     */
    public void invalidate(String templateId, String version) {
        cache.invalidate(new TemplateCacheKey(templateId, version));
    }

    ExecutionData get(String templateId, String version) {
        TemplateCacheKey key = new TemplateCacheKey(templateId, version);
        return cache.getIfPresent(key);
    }

    private record TemplateCacheKey(String templateId, String version) {
    }

    private record ExecutionData() {
    }
}
