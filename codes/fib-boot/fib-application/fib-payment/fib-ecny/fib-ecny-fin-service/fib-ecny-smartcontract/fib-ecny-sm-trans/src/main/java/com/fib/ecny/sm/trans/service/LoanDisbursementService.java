package com.fib.ecny.sm.trans.service;

public interface LoanDisbursementService {

    /**
     * ecnyEGZY303-智能放款
     */
    void executeLoanDisbursement(String body,String ids);

    /**
     *
     */
    void executeLoanPay();
}
