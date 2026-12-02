package com.fib.ecny;

import com.alibaba.ttl.threadpool.TtlExecutors;
import com.fib.ecny.sm.runenv.env.context.CmdContext;
import com.fib.ecny.sm.runenv.env.context.CmdContextHolder;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) throws Exception {
        ExecutorService originPool = Executors.newFixedThreadPool(4);

        ExecutorService ttlExecutor = TtlExecutors.getTtlExecutorService(originPool);

        System.out.println("Hello World!");
        CmdContext ctx = CmdContext.builder().contractId("CMD20261202001").build();
        CmdContextHolder.setContext(ctx);
        try (AutoCloseable ignored = CmdContextHolder.with(ctx)) {
            ttlExecutor.submit(()->doBiz());
        }
        System.out.println("aaaa=="+CmdContextHolder.getContext());
    }

    private static void doBiz() {
        System.out.println(CmdContextHolder.getContext().getContractId());

    }
}
