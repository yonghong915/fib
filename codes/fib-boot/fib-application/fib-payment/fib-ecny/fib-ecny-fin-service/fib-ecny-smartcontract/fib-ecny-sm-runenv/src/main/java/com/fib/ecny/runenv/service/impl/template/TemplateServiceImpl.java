package com.fib.ecny.runenv.service.impl.template;

import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.entity.ContractTemplateDeployReq;
import com.fib.ecny.runenv.service.ContractTemplateService;
import com.fib.ecny.runenv.service.TemplateService;
import com.fib.ecny.runenv.service.TransactionService;
import com.fib.ecny.runenv.storage.entity.ContractTemplate;
import com.fib.ecny.runenv.storage.entity.Transaction;
import org.springframework.stereotype.Service;

@Service
public class TemplateServiceImpl implements TemplateService {
    private final ContractTemplateService contractTemplateService;
    private final ContractTemplateExecutionCache contractTemplateExecutionCache;
    private final TransactionService transactionService;
    public TemplateServiceImpl(ContractTemplateService contractTemplate, ContractTemplateExecutionCache contractTemplateExecutionCache, TransactionService transactionService) {
        this.contractTemplateService = contractTemplate;
        this.contractTemplateExecutionCache = contractTemplateExecutionCache;
        this.transactionService = transactionService;
    }

    @Override
    public boolean deployTemplate(InstructionReq<ContractTemplateDeployReq> req) {
        ContractTemplateDeployReq actionReq = req.getActionReq();
        ContractTemplate contractTemplate = new ContractTemplate();
        contractTemplateService.save(contractTemplate);
        contractTemplateExecutionCache.invalidate(actionReq.getTemplateId(), actionReq.getVersion());


        Transaction transaction = transactionService.getByInstructionId(req.getInstructionId());
        transaction.setCtrctTmplId(actionReq.getTemplateId());

        return false;
    }
}
