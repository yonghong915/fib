package com.fib.ecny.runenv.api;

public interface ContractManageClient {

    boolean templateDeploy(TemplateDeployCmd cmd);


    record TemplateDeployCmd(String templateId, String tmplVrsn, String tmplateName, String ctrctSceneTp,
                             byte[] codeBytes, byte[] descBytes, byte[] sign, Object ctrlObj) {
    }
}
