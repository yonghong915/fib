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

@Service
public class CmdRunnerService {
    private final List<CmdProcessor> txProcessors = new ArrayList<>();
    private final List<CmdProcessor> manageProcessors = new ArrayList<>();
    private final TransactionService transactionService;
    private final ObjectMapper objectMapper;
    private final ContractInstanceService contractInstanceService;
    private final ContractWalletService contractWalletService;
    private final ContractTemplateExecutionCache contractTemplateExecutionCache;
    private final SeqNoGenerator seqNoGeneratior;

    public CmdRunnerService(List<CmdProcessor> processors, TransactionService transactionService, ObjectMapper objectMapper, ContractInstanceService contractInstanceService,
                            ContractWalletService contractWalletService, ContractTemplateExecutionCache contractTemplateExecutionCache, SeqNoGenerator seqNoGeneratior) {
        this.transactionService = transactionService;
        this.objectMapper = objectMapper;
        this.contractInstanceService = contractInstanceService;
        this.contractWalletService = contractWalletService;
        this.contractTemplateExecutionCache = contractTemplateExecutionCache;
        this.seqNoGeneratior = seqNoGeneratior;

        for (CmdProcessor processor : processors) {
            if (processor.requiresTransaction()) {
                txProcessors.add(processor);
            } else {
                manageProcessors.add(processor);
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

    public InstructionRsp<?> runManageCmd(InstructionReq<ContractTemplateDeployReq> req) {
        int actionTypeCode = req.getActionType();
        ActionType actionType = parseActionType(req);
        if (Objects.isNull(actionType)) {
            return buildUnknownActionTypeRsp(req);
        }
        Optional<CmdProcessor> processorOpt = manageProcessors.stream().filter(p -> p.supports(actionType)).findFirst();
        if (processorOpt.isEmpty()) {
            return buildUnknownActionTypeRsp(req);
        }
        CmdProcessor processor = processorOpt.get();
        return processor.process(req, null);//Transaciton
    }

    private InstructionRsp<?> buildUnknownActionTypeRsp(InstructionReq<ContractTemplateDeployReq> req) {
        return null;
    }

    private ActionType parseActionType(InstructionReq<ContractTemplateDeployReq> req) {
        return ActionType.fromCode(req.getActionType());
    }
}