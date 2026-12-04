package com.fib.ecny.runenv.env.oracle.service;

import com.fib.ecny.runenv.env.config.sdk.OracleResult;
import com.fib.ecny.runenv.env.context.CmdContext;

public interface OracleService {
    OracleResult query(CmdContext cmdContext, String runCtxId, long type, byte[] input);
}
