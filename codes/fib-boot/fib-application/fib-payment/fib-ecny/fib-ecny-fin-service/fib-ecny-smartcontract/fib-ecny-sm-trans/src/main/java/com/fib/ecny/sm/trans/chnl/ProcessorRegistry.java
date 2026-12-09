package com.fib.ecny.sm.trans.chnl;

import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 渠道交易处理器注册表
 */
@Component
public class ProcessorRegistry {
    private final Map<String, ChnlProcessor<?>> byTranCode = new LinkedHashMap<>();

    public ProcessorRegistry(List<ChnlProcessor<?>> processors) {
        for (ChnlProcessor<?> processor : processors) {
            String tranCode = processor.tranCode();
            ChnlProcessor<?> exist = byTranCode.putIfAbsent(tranCode, processor);
            if (Objects.nonNull(exist)) {
                throw new RuntimeException("");
            }
        }
    }

    public ChnlProcessor<?> find(String tranCode) {
        return byTranCode.get(tranCode);
    }
}
