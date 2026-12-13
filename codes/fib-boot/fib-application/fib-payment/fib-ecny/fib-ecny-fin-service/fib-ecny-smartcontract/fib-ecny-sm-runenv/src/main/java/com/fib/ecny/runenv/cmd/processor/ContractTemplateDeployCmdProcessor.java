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

/**
 * 合约模板部署处理器:处理CONTRACT_TEMPLATE_DEPLOY指令，委托TemplateService执行模板部署
 */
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
        //返回成功应答
        return InstructionRsp.<Void>builder()
                .instructionId(instructionReq.getInstructionId())
                .rejectCode(ErrorCode.DCEP.SUCCESS.getCode())
                .msg(ErrorCode.DCEP.SUCCESS.getDesc()).build();
    }

    /**
     *
     * @param req
     * @param clazz
     * @param <T>
     * @return
     */
    private <T> InstructionReq<T> convertReq(InstructionReq<?> req, Class<T> clazz) {
        InstructionReq<T> typedReq = new InstructionReq<>();
        //创建新的类型化指令请求
        typedReq.setInstructionId(req.getInstructionId());//指令ID
        typedReq.setActionType(req.getActionType());//操作类型
        //将泛型actionReq转换为具体类型
        typedReq.setActionReq(objectMapper.convertValue(req.getActionReq(), clazz));
        //返回类型化后的指令请求
        return typedReq;
    }
}
