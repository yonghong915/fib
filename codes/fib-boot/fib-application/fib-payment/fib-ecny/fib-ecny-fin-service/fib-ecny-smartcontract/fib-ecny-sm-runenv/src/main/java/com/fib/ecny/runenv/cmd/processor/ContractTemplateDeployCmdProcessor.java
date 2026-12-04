package com.fib.ecny.runenv.cmd.processor;

import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.runenv.api.dto.action.Transaction;
import com.fib.ecny.runenv.cmd.contract.CmdProcessor;
import com.fib.ecny.runenv.enums.ActionType;
import com.fib.ecny.runenv.service.TemplateService;

public class ContractTemplateDeployCmdProcessor implements CmdProcessor {
    private final TemplateService templateService;

    public ContractTemplateDeployCmdProcessor(TemplateService templateService) {
        this.templateService = templateService;
    }

    @Override
    public boolean supports(ActionType actionType) {
        return ActionType.CONTRACT_TEMPLATE_DEPLOY == actionType;
    }

    @Override
    public boolean requiresTransaction() {
        return false;
    }

    @Override
    public InstructionRsp<?> process(InstructionReq<?> instructionReq, Transaction transaction) {
        return null;
    }
}
