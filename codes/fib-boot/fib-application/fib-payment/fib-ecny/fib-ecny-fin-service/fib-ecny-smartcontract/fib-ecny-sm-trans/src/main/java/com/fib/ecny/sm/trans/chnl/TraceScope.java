package com.fib.ecny.sm.trans.chnl;

public class TraceScope implements AutoCloseable{
    public TraceScope(String previous) {
        
    }

    @Override
    public void close() throws Exception {
        TraceContext.clear();
    }
}
