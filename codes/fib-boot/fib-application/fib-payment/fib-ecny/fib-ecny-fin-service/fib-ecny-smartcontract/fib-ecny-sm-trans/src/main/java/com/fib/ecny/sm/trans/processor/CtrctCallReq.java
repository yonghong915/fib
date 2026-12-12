package com.fib.ecny.sm.trans.processor;

public record CtrctCallReq(CtrctCallParam ctrctCallParam) {

    record CtrctCallParam(String callPath) {
    }
}
