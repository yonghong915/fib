package com.fib.ecny.controller.contract;

import com.fib.ecny.common.util.AppUtils;
import com.fib.ecny.contract.service.TemplateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contract/template")
public class TqzTplInfoController {
    private final TemplateService templateService;

    public TqzTplInfoController(TemplateService templateService) {
        this.templateService = templateService;
    }

    /**
     * 部署指定版本的合约模板到运行环境：以本方机构编码作为请求方，调用运行环境部署接口完成 WASM/YAML，文件下载与合约部署
     *
     * @param templateId
     * @param tmplVrsn
     */
    @GetMapping("/downlaod/{templateId}")
    public void download(@PathVariable String templateId, @RequestParam(required = false) String tmplVrsn) {
        String instnId = AppUtils.orgCode();
        templateService.downloadTemplate(instnId, templateId, tmplVrsn);
    }
}
