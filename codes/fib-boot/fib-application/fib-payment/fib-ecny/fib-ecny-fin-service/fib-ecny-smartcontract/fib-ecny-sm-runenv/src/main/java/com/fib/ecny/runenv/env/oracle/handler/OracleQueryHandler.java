package com.fib.ecny.runenv.env.oracle.handler;

import com.fib.ecny.runenv.enums.OracleType;
import com.fib.ecny.runenv.env.config.sdk.OracleResult;
import com.fib.ecny.runenv.env.context.CmdContext;

public interface OracleQueryHandler {
    OracleType getOracleType();

    OracleResult query(CmdContext cmdContext, String runCtxId, byte[] condition);
}
