package com.fib.ecny.runenv.service;

import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.entity.ContractTemplateDeployReq;

public interface TemplateService {
    boolean deployTemplate(InstructionReq<ContractTemplateDeployReq> req);
}
