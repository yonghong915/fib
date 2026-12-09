package com.fib.ecny.sm.trans.chnl;

import org.slf4j.MDC;

public class TraceContext {
    private final static String TRACE_ID = "trace:id";

    public static TraceScope open(String traceId) {
        String previous = current();
        set(traceId);
        return new TraceScope(previous);
    }

    private static void set(String traceId) {
        MDC.put(TRACE_ID, traceId);
    }

    public static String current() {
        return MDC.get(TRACE_ID);
    }

    public static void clear() {
        MDC.clear();
    }
}
