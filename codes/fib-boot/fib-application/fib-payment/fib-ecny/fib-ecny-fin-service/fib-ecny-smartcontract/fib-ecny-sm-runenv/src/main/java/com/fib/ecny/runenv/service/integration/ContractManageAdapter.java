package com.fib.ecny.runenv.service.integration;

import com.fib.ecny.runenv.api.ContractManageClient;
import com.fib.ecny.runenv.cmd.CmdRunnerService;

public class ContractManageAdapter extends AbstractContractRuntimeAdapter implements ContractManageClient {
   private CmdRunnerService cmdRunnerService;
    @Override
    public boolean templateDeploy(TemplateDeployCmd cmd) {
        ContractTemplateDeployReq actionReq = ContractTemplateDeployReq.builder().templatedId(cmd.templateId()).build();

        InstructionReq<ContractTemplateDeployReq> req = InstructionReq<ContractTemplateDeployReq>.builder().build();

        resp = cmdRunnerService.runManageCmd(req);
        return isSucess(resp);
    }
}
