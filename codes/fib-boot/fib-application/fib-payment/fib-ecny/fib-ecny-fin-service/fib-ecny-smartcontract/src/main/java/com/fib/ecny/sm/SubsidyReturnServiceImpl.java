package com.fib.ecny.sm;

import java.util.function.BiFunction;

public class SubsidyReturnServiceImpl {
    public SubsidyReturnStep executeSteps(ReturnContext ctx, ReturnStep startStep) {
        ReturnStep step = startStep;
        while (step != ReturnStep.TERMINAL) {
            StepResult sr = step.handler.apply(this, ctx);
            if (sr.terminal) {
                return toResult(ctx.existing);
            }
            step = sr.nextStep;
        }
        return toResult(ctx.existing);
    }

    static class SubsidyReturnStep {

    }

    private SubsidyReturnStep toResult(Object obj) {
        return new SubsidyReturnStep();
    }

    private static enum ReturnStep {
        CONTRACT_RETURN(5, doContractReturn()),
        FUND_TRANSFER(6, fundTransfer()),
        TERMINAL(99, null);

        private static BiFunction<SubsidyReturnServiceImpl, ReturnContext, StepResult> fundTransfer() {
            return null;
        }

        private static BiFunction<SubsidyReturnServiceImpl, ReturnContext, StepResult> doContractReturn() {
            return null;
        }

        private final Integer stepNo;
        private final BiFunction<SubsidyReturnServiceImpl, ReturnContext, StepResult> handler;

        ReturnStep(Integer stepNo, BiFunction<SubsidyReturnServiceImpl, ReturnContext, StepResult> handler) {
            this.stepNo = stepNo;
            this.handler = handler;
        }

        private static ReturnStep doContractReturn(SubsidyReturnServiceImpl s, ReturnContext ctx) {
            return ReturnStep.TERMINAL;
        }

        private static ReturnStep fundTransfer(SubsidyReturnServiceImpl s, ReturnContext ctx) {
            return ReturnStep.TERMINAL;
        }

    }

    private static class StepResult {
        final boolean terminal;
        final ReturnStep nextStep;

        private StepResult(boolean terminal, ReturnStep nextStep) {
            this.terminal = terminal;
            this.nextStep = nextStep;
        }

        static StepResult terminal() {
            return new StepResult(true, ReturnStep.TERMINAL);
        }

        static StepResult continueTo(ReturnStep nextStep) {
            return new StepResult(false, nextStep);
        }
    }
}
