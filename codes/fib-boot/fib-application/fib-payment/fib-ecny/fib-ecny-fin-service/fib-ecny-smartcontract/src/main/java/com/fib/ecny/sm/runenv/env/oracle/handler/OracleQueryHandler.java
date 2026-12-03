package com.fib.ecny.sm.runenv.env.oracle.handler;

import com.fib.ecny.sm.enums.OracleType;
import com.fib.ecny.sm.runenv.env.context.CmdContext;
import com.fib.ecny.sm.runenv.env.sdk.env.OracleResult;

public interface OracleQueryHandler {
    OracleType getOracleType();

    OracleResult query(CmdContext cmdContext, String runCtxId, byte[] condition);
}
