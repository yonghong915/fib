package com.fib.ecny.sm.runenv.env.context;

import com.alibaba.ttl.TransmittableThreadLocal;

public class CmdContextHolder {
    private static final TransmittableThreadLocal<CmdContext> CMD_CONTEXT_TTL = new TransmittableThreadLocal<>();

    private CmdContextHolder() {
    }

    public static void setContext(CmdContext context) {
        CMD_CONTEXT_TTL.set(context);
    }

    public static CmdContext getContext() {
        return CMD_CONTEXT_TTL.get();
    }

    // 【必须】清理，防止线程池内存泄漏
    public static void clear() {
        CMD_CONTEXT_TTL.remove();
    }

    public static AutoCloseable with(CmdContext ctx) {
        setContext(ctx);
        return CmdContextHolder::clear;
    }
}
