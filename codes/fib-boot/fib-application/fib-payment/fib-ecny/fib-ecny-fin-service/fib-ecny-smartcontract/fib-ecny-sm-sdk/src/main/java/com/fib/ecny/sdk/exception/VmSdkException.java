package com.fib.ecny.sdk.exception;

import com.fib.ecny.sdk.enums.VMErrorCode;

public class VmSdkException extends RuntimeException {
    private int code;
    private String msg;

    public VmSdkException(int code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }

    public VmSdkException(VMErrorCode errorCode) {
        super(errorCode.getMsg());
        this.code = errorCode.getCode();
        this.msg = errorCode.getMsg();
    }

    public VmSdkException(int code, String msg, Throwable e) {
        super(msg, e);
        this.code = code;
        this.msg = msg;
    }

    public VmSdkException(VMErrorCode errorCode, Throwable e) {
        super(errorCode.getMsg(), e);
        this.code = errorCode.getCode();
        this.msg = errorCode.getMsg();
    }

    public String getMsg() {
        return this.msg;
    }
}
