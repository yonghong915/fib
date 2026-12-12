package com.fib.ecny.message.dispatch;

import com.fib.ecny.message.context.MessageContext;

/**
 * 报文业务处理器
 *
 * @param <T>
 */
public interface DcepMessageHandler<T> {
    void handle(T body, MessageContext ctx);
}
