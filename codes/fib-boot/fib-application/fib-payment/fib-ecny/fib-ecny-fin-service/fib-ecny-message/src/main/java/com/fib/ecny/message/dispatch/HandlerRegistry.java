package com.fib.ecny.message.dispatch;

import com.fib.ecny.common.exception.CommonException;
import com.fib.ecny.message.context.MessageContext;
import com.fib.ecny.message.registry.DcepMessageDefinition;
import com.fib.ecny.message.registry.DcepMessageRegistry;
import org.springframework.core.GenericTypeResolver;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 分发注册表
 */
public class HandlerRegistry {
    Map<String, DcepMessageHandler<Object>> byType = new LinkedHashMap<>();

    public HandlerRegistry(List<DcepMessageHandler<?>> handlers, DcepMessageRegistry registry) {
        for (DcepMessageHandler<?> handler : handlers) {
            Class<?> bodyType = GenericTypeResolver.resolveTypeArgument(handler.getClass(), DcepMessageHandler.class);
            if (Objects.isNull(bodyType)) {
                throw new CommonException("无法解析 Handler {} 的报文体泛型类型", handler.getClass().getName());
            }
            DcepMessageDefinition def = registry.requireByBody(bodyType);
            DcepMessageHandler<Object> exist = byType.putIfAbsent(def.msgType(), (DcepMessageHandler<Object>) handler);
            if (Objects.nonNull(exist)) {
                throw new CommonException("报文类型 {} 存在多个 Handler:{} 与 {}", def.msgType(), exist.getClass().getName(), handler.getClass().getName());
            }
        }
    }

    public boolean hasHandler(String msgType) {
        return byType.containsKey(msgType);
    }

    public void dispatch(MessageContext ctx,Object body){
        DcepMessageHandler<Object> handler = byType.get(ctx.msgType());
        if(Objects.isNull(handler)){
            throw new CommonException("报文类型 {} 无业务处理器",ctx.msgType());
        }
        handler.handle(body,ctx);
    }
}
