package com.fib.ecny.sm.runenv.env.sdk.env;

public interface VmEnvInterface {
    long envGetBalance(String txId);

    void envPromiseBatchFunctionCall(String runCtxId, List<FunctionCallParty> funcationCallList, long amount, String callback, byte[] arg) throws VmSdkException;

    OracleResult envOracle(String runCtxId, long type, byte[] input) throws VmSdkException;

    void envLog(String runCtxId, String logName, byte[] logData) throws VmSdkException;

    void envDebug(String runCtxId, String debug) throws VmSdkException;

    void envSelfDestruct(String runCtxId) throws VmSdkException;
}
