package com.fib.ecny.runenv.service.integration;

import com.fib.ecny.runenv.api.ContractManageClient;
import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.runenv.api.dto.entity.ContractTemplateDeployReq;
import com.fib.ecny.runenv.cmd.CmdRunnerService;
import com.fib.ecny.runenv.enums.ActionType;
import com.fib.ecny.runenv.storage.entity.ContractTemplate;

public class ContractManageAdapter extends AbstractContractRuntimeAdapter implements ContractManageClient {
    private CmdRunnerService cmdRunnerService;
    private InstructionIdGenerator instructionIdGenerator;

    @Override
    public boolean templateDeploy(TemplateDeployCmd cmd) {
        ContractTemplate template = new ContractTemplate();
        ContractTemplateDeployReq actionReq = ContractTemplateDeployReq.builder()
                .templateId(cmd.templateId())//模板ID
                .version(cmd.version())//模板版本
                .name(cmd.name())//模板名称
                .type(cmd.type())//模板类型
                .code(cmd.code())//模板代码(WASM字节码)
                .description(cmd.description())//模板描述
                .sign(cmd.sign())//模板签名
                .ctrlObj(cmd.ctrlObj()).build();
        String instructionId = instructionIdGenerator.generate();
        //构建指令请求体
        InstructionReq<ContractTemplateDeployReq> req = InstructionReq.<ContractTemplateDeployReq>builder()
                .instructionId(instructionId)//生成指令ID
                .actionType(ActionType.CONTRACT_TEMPLATE_DEPLOY.getCode())//动作类型-模板部署
                .actionReq(actionReq)//模板部署请求体
                .build();
        //下发管理类指令到运行环境执行，返回原始应答
        InstructionRsp<?> rsp = cmdRunnerService.runManageCmd(req);
        return isSucess(rsp);
    }

    private boolean isSucess(InstructionRsp<?> rsp) {
        return false;
    }
}
