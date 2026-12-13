package com.fib.ecny.contract.service.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.fib.ecny.base.exception.BizException;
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

    /**
     * 前置校验版本存在且未部署；部署标识三态流转（部署中->已部署/失效回退）。文件下载与 SM3 校验待对应能力就绪后补齐。
     *
     * @param instnId
     * @param templateId
     * @param tmplVrsn
     */
    @Override
    public void downloadTemplate(String instnId, String templateId, String tmplVrsn) {
        //校验机构编码(instnId)，合约模板ID(templateId)，模板版本号(tmplVrsn)非空
        Assert.isFalse(ObjectUtil.isEmpty(instnId), () -> new BizException("机构编码不能为空"));
        Assert.isFalse(ObjectUtil.isEmpty(templateId), () -> new BizException("合约模板ID不能为空"));
        Assert.isFalse(ObjectUtil.isEmpty(tmplVrsn), () -> new BizException("模板版本号不能为空"));

        //模板版本有效性校验：查询模板版本信息-通过合约模板ID(ctrct_tmpl_id)、模板版本号(tmpl_ver)查询模板版本记录(tqz_tpl_version_info)
        //模板主表有效性与状态校验:通过合约模板ID(ctrct_tmpl_id)查询模板主记录(tqz_tpl_info)
        //校验记录不存在或未设置合约模板类型(ctrct_scene_tp)-ContractScenarioType
        //模板状态/模板版本状态校验
        //校验当前模板版本部署标识:dply_env_flag 是否为未部署(NOT_DEPLOYED，状态值为0)


        String templateName = "";
        byte[] sign = new byte[0];
        int ctrctSceneTp = 0;//base.getCtrctSceneTp()
        Object ctrlObj = null;//base.getCtrlObj()
        TmplVersion version = new TmplVersion();
        //从CSP下载wasm(编译后的智能合约字节码，运行在沙箱画的虚拟机/WebAssembly Runtime中包含合约的业务逻辑、对外
        //暴露的执行函数)代码文件-code_file_url
        byte[] codeBytes = CspUtils.download(cspProperties.getBucketName(), version.getCodeFileUrl());

        //从CSP下载yaml(合约包的描述文件/清单，告诉运行时应如何加载、识别和管理wasm)，描述文件-code_file_addr
        byte[] descBytes = CspUtils.download(cspProperties.getBucketName(), version.getCodeFileAddr());

        //将当前状态设置为部署中(状态值2)，并按ctrct_tmpl_id与tmpl_ver更新tqz_tpl_version_info表的dply_env_flag字段为部署中；
        //读取模板版本签名 atgr 与模板名称 ctrct_tmpl_nm，组装 TemplateDeployCmd 命令对象


        contractManageClient.templateDeploy(new ContractManageClient.TemplateDeployCmd(templateId, tmplVrsn, templateName, ctrctSceneTp, codeBytes, descBytes, sign, ctrlObj));
        //部署成功：将部署标识更新为已部署(DEPLOYED,状态值为1)，通过 ctrct_tmpl_id 与 tmpl_ver 更新 tqz_tpl_version_info 表的部署标识 DplyEnvFlag字段
    }
}
