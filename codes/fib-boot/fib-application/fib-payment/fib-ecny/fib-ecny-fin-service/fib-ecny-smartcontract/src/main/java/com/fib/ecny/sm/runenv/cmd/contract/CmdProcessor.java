package com.fib.ecny.sm.runenv.cmd.contract;

import com.fib.ecny.sm.enums.ActionType;
import com.fib.ecny.sm.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.sm.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.sm.runenv.api.dto.action.Transaction;

/**
 * 统一指令处理器
 */
public interface CmdProcessor {
    boolean supports(ActionType actionType);

    boolean requiresTransaction();

    InstructionRsp<?> process(InstructionReq<?> instructionReq, Transaction transaction);
}
