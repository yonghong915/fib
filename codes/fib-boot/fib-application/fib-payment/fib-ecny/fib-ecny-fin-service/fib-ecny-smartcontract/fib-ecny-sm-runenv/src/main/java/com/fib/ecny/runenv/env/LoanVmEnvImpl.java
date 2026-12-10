package com.fib.ecny.runenv.env;

import com.fib.ecny.sdk.FunctionCallParty;
import com.fib.ecny.sm.runenv.env.sdk.env.OracleResult;
import com.fib.ecny.sm.runenv.env.sdk.env.VmEnvInterface;
import com.fib.ecny.sm.runenv.env.sdk.env.VmSdkException;

public class LoanVmEnvImpl implements VmEnvInterface {
    @Override
    public long envGetBalance(String txId) {
        return 0;
    }

    @Override
    public void envPromiseBatchFunctionCall(String runCtxId, List<FunctionCallParty> funcationCallList, long amount, String callback, byte[] arg) throws VmSdkException {

    }

    @Override
    public OracleResult envOracle(String runCtxId, long type, byte[] input) throws VmSdkException {
        return null;
    }

    @Override
    public void envLog(String runCtxId, String logName, byte[] logData) throws VmSdkException {

    }

    @Override
    public void envDebug(String runCtxId, String debug) throws VmSdkException {

    }

    @Override
    public void envSelfDestruct(String runCtxId) throws VmSdkException {

    }
}
