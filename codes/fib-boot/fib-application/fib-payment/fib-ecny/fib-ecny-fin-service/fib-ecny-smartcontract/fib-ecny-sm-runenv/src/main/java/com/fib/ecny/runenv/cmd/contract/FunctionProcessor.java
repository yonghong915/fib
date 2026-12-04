package com.fib.ecny.runenv.cmd.contract;

import com.fib.ecny.runenv.api.dto.action.FunctionCallReq;
import com.fib.ecny.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.runenv.enums.ActionType;

/**
 * 合约调用执行器
 */
public interface FunctionProcessor {
    boolean supports(ActionType actionType);

    boolean requiresTransaction();

    InstructionRsp<?> process(FunctionCallReq<?> functionCallReq);
}
