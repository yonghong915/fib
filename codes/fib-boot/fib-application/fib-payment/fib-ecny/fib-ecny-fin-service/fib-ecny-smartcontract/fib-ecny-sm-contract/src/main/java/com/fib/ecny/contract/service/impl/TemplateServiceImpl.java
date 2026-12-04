package com.fib.ecny.contract.service.impl;

import com.fib.ecny.contract.service.TemplateService;
import com.fib.ecny.runenv.api.ContractManageClient;

public class TemplateServiceImpl implements TemplateService {
    private final ContractManageClient contractManageClient;

    public TemplateServiceImpl(ContractManageClient contractManageClient) {
        this.contractManageClient = contractManageClient;
    }

    @Override
    public void downloadTemplate(String instnId, String templateId, String tmplVrsn) {
        String tmplateName = "";
        byte[] codeBytes = new byte[0];
        byte[] descBytes = new byte[0];
        byte[] sign = new byte[0];
        String ctrctSceneTp = "";
        Object ctrlObj = null;
        contractManageClient.templateDeploy(new ContractManageClient.TemplateDeployCmd(templateId, tmplVrsn, tmplateName, ctrctSceneTp, codeBytes, descBytes, sign, ctrlObj));
    }

}
