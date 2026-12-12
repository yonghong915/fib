package com.fib.ecny.common.util;

import com.alibaba.ttl.threadpool.TtlExecutors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Stream;

@Slf4j
@Component
public class AsyncPoolManager {
    private final Map<String, Executor> pools = new ConcurrentHashMap<>();
    private static final int FALLBACK_CORE = 20;
    private static final int FALLBACK_MAX_SIZE = 20;
    private static final int FALLBACK_QUEUE_CAPACITY = 20;
    private static final int FALLBACK_KEEP_ALIVE = 20;
    private final AsyncPoolProperties properties;

    public AsyncPoolManager(AsyncPoolProperties properties) {
        this.properties = properties;
    }

    public Executor getExecutor(String name) {
        return pools.computeIfAbsent(name, this::create);
    }

    private Executor create(String name) {
        AsyncPoolProperties.PoolProps props = properties.getPools().get(name);
        if (Objects.isNull(props)) {
            log.warn("线程池[{}]未在 async.pool.pools 配置，按defaults参数创建", name);
        }
        AsyncPoolProperties.PoolProps defaults = properties.getDefaults();
        int core = Stream.of(props, defaults).filter(Objects::nonNull).map(p -> p.getCoreSize()).filter(Objects::nonNull).findFirst().orElse(FALLBACK_CORE);

        int max = Stream.of(props, defaults).filter(Objects::nonNull).map(p -> p.getMaxSize()).filter(Objects::nonNull).findFirst().orElse(FALLBACK_MAX_SIZE);
        int queue = Stream.of(props, defaults).filter(Objects::nonNull).map(p -> p.getQueueCapacity()).filter(Objects::nonNull).findFirst().orElse(FALLBACK_QUEUE_CAPACITY);
        int keepAlive = Stream.of(props, defaults).filter(Objects::nonNull).map(p -> p.getKeepAliveSeconds()).filter(Objects::nonNull).findFirst().orElse(FALLBACK_KEEP_ALIVE);
        AsyncPoolProperties.RejectPolicy rejectPolicy = Objects.nonNull(props.getRejectPolicy()) ? props.getRejectPolicy() : AsyncPoolProperties.RejectPolicy.ABORT;
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(core);
        executor.setMaxPoolSize(Math.max(core, max));
        executor.setQueueCapacity(queue);
        executor.setKeepAliveSeconds(keepAlive);
        executor.setThreadNamePrefix("async-pool-" + name);
        // 拒绝策略：调用者线程执行
        executor.setRejectedExecutionHandler(rejectPolicy.handler(name));
//        new ThreadPoolExecutor.CallerRunsPolicy()
//        executor.setTaskDecorator(taskDecorator);
        // 等待所有任务完成再关闭
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(60);
        executor.initialize();
        return TtlExecutors.getTtlExecutor(executor.getThreadPoolExecutor());
    }
}
