package com.fib.ecny.sm.runenv.cmd.contract;

import com.fib.ecny.sm.enums.ActionType;
import com.fib.ecny.sm.runenv.api.dto.action.FunctionCallReq;
import com.fib.ecny.sm.runenv.api.dto.action.InstructionRsp;

/**
 * 合约调用执行器
 */
public interface FunctionProcessor {
    boolean supports(ActionType actionType);

    boolean requiresTransaction();

    InstructionRsp<?> process(FunctionCallReq<?> functionCallReq);
}
