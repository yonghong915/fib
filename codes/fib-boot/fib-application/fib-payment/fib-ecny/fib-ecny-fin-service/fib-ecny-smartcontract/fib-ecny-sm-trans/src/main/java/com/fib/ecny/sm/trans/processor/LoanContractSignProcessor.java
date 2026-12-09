package com.fib.ecny.sm.trans.processor;

import com.fib.ecny.sm.trans.service.LoanDisbursementService;

/**
 * 智能贷款签约处理器-ecnyEGZY302-贷款合约签约
 * <p>
 *     <ul>
 *         <li>dd</li>
 *     </ul>
 * </p>
 */
public class LoanContractSignProcessor extends LoanDisbursementProcessor {

    private final LoanDisbursementService loanDisbursementService;

    public LoanContractSignProcessor(LoanDisbursementService loanDisbursementService) {
        this.loanDisbursementService = loanDisbursementService;
    }
}
