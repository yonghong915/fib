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

    @Override
    public boolean templateDeploy(TemplateDeployCmd cmd) {
        ContractTemplate template = new ContractTemplate();
        ContractTemplateDeployReq actionReq = ContractTemplateDeployReq.builder().templateId(cmd.templateId())
                .version(template.getVersion()).name(template.getTemplateName()).type(template.getType()).code(template.getCode()).description(template.getDescription())
                .sign(template.getSign()).ctrlObj(template.getCtrlObj()).build();
        String instructionId = "";
        InstructionReq<ContractTemplateDeployReq> req = InstructionReq.<ContractTemplateDeployReq>builder().instructionId(instructionId).actionType(ActionType.CONTRACT_TEMPLATE_DEPLOY.getCode()).build();

        InstructionRsp<?> resp = cmdRunnerService.runManageCmd(req);
        return isSucess(resp);
    }

    private boolean isSucess(InstructionRsp<?> resp) {
        return false;
    }
}
