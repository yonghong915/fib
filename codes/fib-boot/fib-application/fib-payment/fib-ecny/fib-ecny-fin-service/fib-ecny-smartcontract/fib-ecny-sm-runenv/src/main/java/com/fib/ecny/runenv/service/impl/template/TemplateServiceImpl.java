package com.fib.ecny.runenv.service.impl.template;

import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.entity.ContractTemplateDeployReq;
import com.fib.ecny.runenv.service.ContractTemplateService;
import com.fib.ecny.runenv.service.TemplateService;
import com.fib.ecny.runenv.service.TransactionService;
import com.fib.ecny.runenv.storage.entity.ContractTemplate;
import com.fib.ecny.runenv.storage.entity.Transaction;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 合约模板管理服务实现
 */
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

    /**
     * 部署合约模板：校验模板是否存在->新增模板记录->失效执行缓存->更新事务记录
     *
     * @param req
     * @return
     */
    @Override
    public boolean deployTemplate(InstructionReq<ContractTemplateDeployReq> req) {
        //获取模板部署请求体
        ContractTemplateDeployReq actionReq = req.getActionReq();

        //根据 templateId+version检查模板是否已存在(防止重复部署)
        //新增合约模板记录-tqz_env_tpl_info,状态设为已部署/正常
        ContractTemplate contractTemplate = new ContractTemplate();
        contractTemplateService.save(contractTemplate);
        contractTemplateExecutionCache.invalidate(actionReq.getTemplateId(), actionReq.getVersion());

        //查询/更新运行环境交易流水表
        Transaction transaction = transactionService.getByInstructionId(req.getInstructionId());
        //不为空并更新合约的模板
        if (Objects.nonNull(transaction)) {
            //关联模板ID到事务记录
            transaction.setCtrctTmplId(actionReq.getTemplateId());
        }


        return false;
    }
}
