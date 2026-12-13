package com.fib.ecny.runenv.api;

/**
 * 合约管理客户端-模板/产品部署与状态、实例创建/升级/状态变更，实例视图查询，以及底层函数调用与转账
 */
public interface ContractManageClient {

    /**
     * 部署合约模板
     *
     * @param cmd
     * @return
     */
    boolean templateDeploy(TemplateDeployCmd cmd);

    /**
     *
     * @param templateId   模板ID
     * @param version     版本号
     * @param name 模板名称
     * @param type 合约场景类型
     * @param code    wasm字节数组
     * @param description    yaml字节数组
     * @param sign         签名
     * @param ctrlObj      控制对象
     */
    record TemplateDeployCmd(String templateId, String version, String name, Integer type,
                             byte[] code, byte[] description, byte[] sign, Object ctrlObj) {
    }
}
