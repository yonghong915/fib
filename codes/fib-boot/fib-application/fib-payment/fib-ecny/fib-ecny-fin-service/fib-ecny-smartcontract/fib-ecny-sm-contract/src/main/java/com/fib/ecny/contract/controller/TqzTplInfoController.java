package com.fib.ecny.contract.controller;

import com.fib.ecny.contract.service.TemplateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contract/template")

public class TqzTplInfoController {
    private final TemplateService templateService;

    public TqzTplInfoController(TemplateService templateService) {
        this.templateService = templateService;
    }

    @GetMapping("/downlaod/{templateId}")
    public void download(@PathVariable String templateId, @RequestParam(required = false) String tmplVrsn) {
        String instnId = "C101020202";
        templateService.downloadTemplate(instnId, templateId, tmplVrsn);
    }
}
