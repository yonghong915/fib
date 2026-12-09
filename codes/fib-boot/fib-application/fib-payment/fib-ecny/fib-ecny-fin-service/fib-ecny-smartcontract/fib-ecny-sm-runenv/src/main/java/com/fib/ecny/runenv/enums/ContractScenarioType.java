package com.fib.ecny.runenv.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 智能合约场景类型
 */
@AllArgsConstructor
@Getter
public enum ContractScenarioType {
    CONSUME_CONTRACT("ConSumeContract", "消费"),
    SUBSIDY_CONTRACT("SubsidyContract", "代发"),
    LOAN_CONTRACT("LoanContract", "贷款"),
    COLLECTION_CONTRACT("CollectionContract", "委托收款");

    /**
     * 智能合约场景码
     */
    private final String code;

    /**
     * 智能合约场景描述
     */
    private final String desc;
}
