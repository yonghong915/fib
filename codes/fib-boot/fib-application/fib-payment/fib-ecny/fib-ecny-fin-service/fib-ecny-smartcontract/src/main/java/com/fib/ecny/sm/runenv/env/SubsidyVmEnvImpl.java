package com.fib.ecny.sm.runenv.env;

import com.fib.ecny.sm.runenv.env.context.CmdContext;
import com.fib.ecny.sm.runenv.env.context.CmdContextHolder;
import com.fib.ecny.sm.runenv.env.oracle.service.OracleService;
import com.fib.ecny.sm.runenv.env.sdk.env.OracleResult;
import com.fib.ecny.sm.runenv.env.sdk.env.VmEnvInterface;
import com.fib.ecny.sm.runenv.env.sdk.env.VmSdkException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SubsidyVmEnvImpl implements VmEnvInterface {
    private final OracleService oracleService;

    @Override
    public long envGetBalance(String txId) {
        CmdContext cmdContext = CmdContextHolder.getContext();

        return 0;
    }

    @Override
    public OracleResult envOracle(String runCtxId, long type, byte[] input) throws VmSdkException {
        CmdContext cmdContext = CmdContextHolder.getContext();
        OracleResult result = oracleService.query(cmdContext, runCtxId, type, input);
        return result;
    }

    @Override
    public void envLog(String runCtxId, String logName, byte[] logData) throws VmSdkException {
//        envLogService.saveLog(traction,runCtxId,logName,logData);
    }

    @Override
    public void envDebug(String runCtxId, String debug) throws VmSdkException {

    }

    @Override
    public void envSelfDestruct(String runCtxId) throws VmSdkException {

    }
}
