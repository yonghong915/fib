package com.fib.ecny.sm.trans.processor;

import com.fib.ecny.message.context.MessageContext;
import com.fib.ecny.message.dispatch.DcepMessageHandler;
import com.fib.ecny.sm.trans.chnl.ProcessorRegistry;
import com.fib.ecny.trans.handler.CallPath;
import com.fib.ecny.trans.handler.ContractCallProcessor;
import com.fib.ecny.trans.handler.ContractCallProcessorRegistry;

import java.util.Objects;

public class Dcep041Handler implements DcepMessageHandler<CtrctCallReq> {
    private final ContractCallProcessorRegistry processorRegistry;

    public Dcep041Handler(ContractCallProcessorRegistry processorRegistry) {
        this.processorRegistry = processorRegistry;
    }

    @Override
    public void handle(CtrctCallReq body, MessageContext ctx) {
        String callPath = Objects.nonNull(body.ctrctCallParam()) ? body.ctrctCallParam().callPath() : null;
        ContractCallProcessor processor = processorRegistry.find(callPath);
        preCheck(body, callPath);
        CtrctCallRspn processResult = processor.process(body, ctx);
        ctx.setResponse(processResult);

        if(CallPath.fromCode(callPath).isPresent()){

        }
    }

    private void preCheck(CtrctCallReq body, String callPath) {

    }
}
