package com.fib.ecny.runenv.cmd;

import com.fib.ecny.runenv.api.dto.action.InstructionReq;
import com.fib.ecny.runenv.api.dto.action.InstructionRsp;
import com.fib.ecny.runenv.api.dto.entity.ContractTemplateDeployReq;
import com.fib.ecny.runenv.cmd.contract.CmdProcessor;
import com.fib.ecny.runenv.enums.ActionType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CmdRunnerService {
    private List<CmdProcessor> txProcessors = new ArrayList<>();
    private List<CmdProcessor> manageProcessors = new ArrayList<>();

    public CmdRunnerService(List<CmdProcessor> processors) {
        for (CmdProcessor processor : processors) {
            if (processor.requiresTransaction()) {
                txProcessors.add(processor);
            } else {
                manageProcessors.add(processor);
            }
        }
    }

    public InstructionRsp<?> runManageCmd(InstructionReq<ContractTemplateDeployReq> req) {
        int actionTypeCode = req.getActionType();
        ActionType actionType = parseActionType(req);
        Optional<CmdProcessor> processorOpt = manageProcessors.stream().filter(p -> p.supports(actionType)).findFirst();
        CmdProcessor processor = processorOpt.get();
        return processor.process(req, null);//Transaciton
    }

    private ActionType parseActionType(InstructionReq<ContractTemplateDeployReq> req) {
        return ActionType.fromCode(req.getActionType());
    }
}