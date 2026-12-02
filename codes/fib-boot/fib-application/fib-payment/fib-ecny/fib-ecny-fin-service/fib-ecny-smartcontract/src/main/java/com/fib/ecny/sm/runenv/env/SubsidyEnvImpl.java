package com.fib.ecny.sm.runenv.env;

import com.alibaba.ttl.TransmittableThreadLocal;
import com.fib.ecny.sm.runenv.env.context.CmdContext;
import com.fib.ecny.sm.runenv.env.context.CmdContextHolder;
import com.fib.ecny.sm.runenv.env.sdk.EnvInterface;

public class SubsidyEnvImpl implements EnvInterface {
    @Override
    public long envGetBalance(String txId) {
        CmdContext cmdContext = CmdContextHolder.getContext();

        return 0;
    }
}
