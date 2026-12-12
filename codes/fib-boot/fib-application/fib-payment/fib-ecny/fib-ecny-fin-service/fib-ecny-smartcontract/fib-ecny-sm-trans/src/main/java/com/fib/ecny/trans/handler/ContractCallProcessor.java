package com.fib.ecny.trans.handler;

import com.fib.ecny.message.context.MessageContext;
import com.fib.ecny.sm.trans.processor.CtrctCallReq;
import com.fib.ecny.sm.trans.processor.CtrctCallRspn;

import java.util.Calendar;

public interface ContractCallProcessor {
    CallPath callPath();

    CtrctCallRspn process(CtrctCallReq body, MessageContext ctx);
}
