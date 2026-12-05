package com.fib.ecny.runenv.cmd.processor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fib.ecny.runenv.api.dto.action.ErrorCode;
import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.runenv.api.dto.entity.ContractTemplateDeployReq;
import com.fib.ecny.runenv.storage.entity.Transaction;
import com.fib.ecny.runenv.cmd.contract.CmdProcessor;
import com.fib.ecny.runenv.enums.ActionType;
import com.fib.ecny.runenv.service.TemplateService;

public class ContractTemplateDeployCmdProcessor implements CmdProcessor {
    private final TemplateService templateService;
    private final ObjectMapper objectMapper;

    public ContractTemplateDeployCmdProcessor(TemplateService templateService, ObjectMapper objectMapper) {
        this.templateService = templateService;
        this.objectMapper = objectMapper;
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
        templateService.deployTemplate(convertReq(instructionReq, ContractTemplateDeployReq.class));

        return InstructionRsp.<Void>builder().instructionId(instructionReq.getInstructionId()).rejectCode(ErrorCode.DCEP.SUCCESS.getCode()).msg(ErrorCode.DCEP.SUCCESS.getDesc()).build();
    }

    private <T> InstructionReq<T> convertReq(InstructionReq<?> req, Class<T> clazz) {
        InstructionReq<T> typeReq = new InstructionReq<>();
        typeReq.setInstructionId(req.getInstructionId());
        typeReq.setActionType(req.getActionType());
        typeReq.setActionReq(objectMapper.convertValue(req.getActionReq(), clazz));
        return typeReq;
    }
}
