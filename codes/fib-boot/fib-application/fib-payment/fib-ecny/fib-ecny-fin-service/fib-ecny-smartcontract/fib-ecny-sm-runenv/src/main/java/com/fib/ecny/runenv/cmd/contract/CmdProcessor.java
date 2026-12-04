package com.fib.ecny.runenv.cmd.contract;

import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.runenv.api.dto.action.Transaction;
import com.fib.ecny.runenv.enums.ActionType;

/**
 * 统一指令处理器
 */
public interface CmdProcessor {
    boolean supports(ActionType actionType);

    boolean requiresTransaction();

    InstructionRsp<?> process(InstructionReq<?> instructionReq, Transaction transaction);
}
