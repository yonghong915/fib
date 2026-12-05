package com.fib.ecny.contract.service.impl;

import com.fib.ecny.contract.service.TemplateService;
import com.fib.ecny.runenv.api.ContractManageClient;
import com.fib.ecny.runenv.enums.CspProperties;
import com.fib.ecny.runenv.enums.CspUtils;
import com.fib.ecny.runenv.storage.entity.TmplVersion;
import org.springframework.stereotype.Service;

@Service
public class TemplateServiceImpl implements TemplateService {
    private final ContractManageClient contractManageClient;
    private final CspProperties cspProperties;

    public TemplateServiceImpl(ContractManageClient contractManageClient, CspProperties cspProperties) {
        this.contractManageClient = contractManageClient;
        this.cspProperties = cspProperties;
    }

    @Override
    public void downloadTemplate(String instnId, String templateId, String tmplVrsn) {
        String tmplateName = "";
        byte[] sign = new byte[0];
        String ctrctSceneTp = "";
        Object ctrlObj = null;
        TmplVersion version = new TmplVersion();
        byte[] codeBytes = CspUtils.download(cspProperties.getBucketName(), version.getCodeFileUrl());
        byte[] descBytes = CspUtils.download(cspProperties.getBucketName(), version.getCodeFileAddr());
        contractManageClient.templateDeploy(new ContractManageClient.TemplateDeployCmd(templateId, tmplVrsn, tmplateName, ctrctSceneTp, codeBytes, descBytes, sign, ctrlObj));
    }
}
