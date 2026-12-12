package com.fib.ecny.message.registry;

import com.fib.ecny.common.exception.CommonException;
import com.fib.ecny.message.annottion.DcepMessage;

import java.util.*;

/**
 * 报文注册表
 */
public class DcepMessageRegistry {
    Map<String, DcepMessageDefinition> byType = new LinkedHashMap<>();
    Map<Class<?>, DcepMessageDefinition> byBodyType = new LinkedHashMap<>();

    public DcepMessageRegistry(Collection<Class<?>> bodyTypes) {
        for (Class<?> bodyType : bodyTypes) {
            DcepMessage meta = bodyType.getAnnotation(DcepMessage.class);
            if (Objects.isNull(meta)) {
                throw new CommonException("报文体类型 {} 缺少 @DcepMessage 注解", bodyType.getName());
            }
            DcepMessageDefinition def = new DcepMessageDefinition(meta.type(), meta.root(), bodyType);
            DcepMessageDefinition exist = byType.putIfAbsent(def.msgType(), def);
            if (Objects.nonNull(exist)) {
                throw new CommonException("报文类型 {} 被重复声明 {} 与 {}", def.msgType(), exist.bodyType().getName(), bodyType.getName());
            }
            byBodyType.put(bodyType, def);
        }
    }

    public DcepMessageDefinition require(String msgType) {
        DcepMessageDefinition def = byType.get(msgType);
        if (Objects.isNull(def)) {
            throw new CommonException("未注册的报文类型：{}", msgType);
        }
        return def;
    }

    public DcepMessageDefinition requireByBody(Class<?> bodyType) {
        DcepMessageDefinition def = byBodyType.get(bodyType);
        if (Objects.isNull(def)) {
            throw new CommonException("未注册的报文类型：{}", bodyType.getName());
        }
        return def;
    }

    public boolean contains(String msgType) {
        return byType.containsKey(msgType);
    }

    public Collection<DcepMessageDefinition> all() {
        return byType.values();
    }
}