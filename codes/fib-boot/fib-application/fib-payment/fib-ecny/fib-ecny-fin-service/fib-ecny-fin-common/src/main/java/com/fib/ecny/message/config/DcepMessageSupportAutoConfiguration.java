package com.fib.ecny.message.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class DcepMessageSupportAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean(SequnenceProvider.class)
    @ConditionalOnClass(name = "cns.s.d.common.redis.utils.SequenceUtils")
    public SequenceProvider redisSequenceProvider(){
        return new RedisSequenceProvier();
    }
}
