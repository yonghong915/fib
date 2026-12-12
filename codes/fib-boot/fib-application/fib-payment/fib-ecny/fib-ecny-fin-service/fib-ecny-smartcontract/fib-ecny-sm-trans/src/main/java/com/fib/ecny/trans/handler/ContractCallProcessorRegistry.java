package com.fib.ecny.trans.handler;

import com.fib.ecny.common.exception.CommonException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 合约调用处理器注册器
 */
public class ContractCallProcessorRegistry {
    Map<String, ContractCallProcessor> byCallPath = new LinkedHashMap<>();

    ContractCallProcessorRegistry(List<ContractCallProcessor> processors) {
        for (ContractCallProcessor processor : processors) {
            CallPath callPath = processor.callPath();
            if (Objects.isNull(callPath)) {
                throw new CommonException("合约调用处理器 {} 未声明 CallPath", processor.getClass().getName());
            }
            ContractCallProcessor exist = byCallPath.putIfAbsent(callPath.getCode(), processor);
            if (Objects.nonNull(exist)) {
                throw new CommonException("调用路径 {} 存在多个处理器 {} 与 {}", callPath.getCode(), exist.getClass().getName(), processor.getClass().getName());
            }
        }
    }

    public ContractCallProcessor find(String callPath) {
        return Objects.isNull(callPath) ? null : byCallPath.get(callPath);
    }
}
