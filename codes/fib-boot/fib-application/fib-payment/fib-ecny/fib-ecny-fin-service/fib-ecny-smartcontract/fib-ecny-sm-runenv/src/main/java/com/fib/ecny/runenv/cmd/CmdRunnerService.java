package com.fib.ecny.runenv.cmd;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.runenv.api.dto.entity.ContractTemplateDeployReq;
import com.fib.ecny.runenv.cmd.contract.CmdProcessor;
import com.fib.ecny.runenv.enums.ActionType;
import com.fib.ecny.runenv.service.ContractInstanceService;
import com.fib.ecny.runenv.service.ContractWalletService;
import com.fib.ecny.runenv.service.TransactionService;
import com.fib.ecny.runenv.service.impl.template.ContractTemplateExecutionCache;
import com.fib.ecny.runenv.service.impl.transaction.SeqNoGenerator;
import com.fib.ecny.runenv.storage.entity.Transaction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * 统一指令执行引擎，作为所有的入口处理总管
 */
@Service
public class CmdRunnerService {
    private final List<CmdProcessor> txProcessors = new ArrayList<>();
    private final List<CmdProcessor> manageProcessors = new ArrayList<>();
    private final TransactionService transactionService;
    private final ObjectMapper objectMapper;
    private final ContractInstanceService contractInstanceService;
    private final ContractWalletService contractWalletService;
    private final ContractTemplateExecutionCache contractTemplateExecutionCache;
    private final SeqNoGenerator seqNoGenerator;

    public CmdRunnerService(List<CmdProcessor> processors, TransactionService transactionService, ObjectMapper objectMapper, ContractInstanceService contractInstanceService,
                            ContractWalletService contractWalletService, ContractTemplateExecutionCache contractTemplateExecutionCache, SeqNoGenerator seqNoGenerator) {
        this.transactionService = transactionService;
        this.objectMapper = objectMapper;
        this.contractInstanceService = contractInstanceService;
        this.contractWalletService = contractWalletService;
        this.contractTemplateExecutionCache = contractTemplateExecutionCache;
        this.seqNoGenerator = seqNoGenerator;

        //遍历所有处理器，按是否需要事务记录分为两组
        for (CmdProcessor processor : processors) {
            if (processor.requiresTransaction()) {
                txProcessors.add(processor);//需要事务流水的处理器(如函数调用、转账)放入txProcessors
            } else {
                manageProcessors.add(processor);//不需要事务流水的管理类处理器(如部署模板、创建实例)放入manageProcessors
            }
        }
    }

    public InstructionRsp<?> runTransactionCmd(InstructionReq<ContractTemplateDeployReq> req) {
        int actionTypeCode = req.getActionType();
        ActionType actionType = parseActionType(req);
        if (Objects.isNull(actionType)) {
            return buildUnknownActionTypeRsp(req);
        }
        Optional<CmdProcessor> processorOpt = txProcessors.stream().filter(p -> p.supports(actionType)).findFirst();
        if (processorOpt.isEmpty()) {
            return buildUnknownActionTypeRsp(req);
        }
        CmdProcessor processor = processorOpt.get();
        Transaction transaction = new Transaction();
        return processor.process(req, transaction);
    }

    /**
     * 执行无状态的管理类指令（如部署模板、创建实例等）
     *
     * @param req
     * @return
     */
    public InstructionRsp<?> runManageCmd(InstructionReq<?> req) {
        int actionTypeCode = req.getActionType();
        ActionType actionType = parseActionType(req);
        if (Objects.isNull(actionType)) {
            return buildUnknownActionTypeRsp(req);
        }
        Optional<CmdProcessor> processorOpt = manageProcessors.stream().filter(p -> p.supports(actionType)).findFirst();
        if (processorOpt.isEmpty()) {
            return buildUnknownActionTypeRsp(req);
        }
        //获取匹配的处理器
        CmdProcessor processor = processorOpt.get();
        //调用处理器执行合约
        return processor.process(req, null);//管理类指令不记录Transaction，直接传null，直接执行，无需事务流水
    }

    private InstructionRsp<?> buildUnknownActionTypeRsp(InstructionReq<?> req) {
        return null;
    }

    private ActionType parseActionType(InstructionReq<?> req) {
        return ActionType.fromCode(req.getActionType());
    }
}