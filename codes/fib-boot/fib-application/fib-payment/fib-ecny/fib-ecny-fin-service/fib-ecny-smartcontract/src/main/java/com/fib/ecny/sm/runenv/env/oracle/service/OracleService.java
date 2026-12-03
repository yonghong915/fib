package com.fib.ecny.sm.runenv.env.oracle.service;

import com.fib.ecny.sm.runenv.env.context.CmdContext;
import com.fib.ecny.sm.runenv.env.sdk.env.OracleResult;

public interface OracleService {
    OracleResult query(CmdContext cmdContext, String runCtxId, long type, byte[] input);
}
