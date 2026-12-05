package com.fib.ecny.runenv.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ActionType {
    TRANSFER(0x0000, "Transfer"),
    FUNCTION_CALL(0x0001, "FunctionCall"),
    FUNCTION_CALLBACK(0x0002, "FunctionCallback"),
    CONTRACT_TEMPLATE_DEPLOY(0x8000, "ContractTemplateDeploy"),
    CONTRACT_TEMPLATE_STATUS_UPDATE(0x8001, "ContractTemplateStatusUpdate"),
    CONTRACT_INSTANCE_CREATE(0x8002, "ContractInstanceCreate"),
    CONTRACT_INSTANCE_UPDATE(0x8003, "ContractInstanceUpdate"),
    CONTRACT_INSTANCE_UPGRADE(0x8004, "ContractInstanceUpgrade"),
    CONTRACT_PRODUCT_DEPLOY(0x8005, "ContractProductDeploy");

    /**
     *
     */
    private final int code;

    /**
     *
     */
    private final String desc;

    public static ActionType fromCode(int code) {
        if (code < 0x0000 || code > 0xFFFF) {
            throw new IllegalArgumentException("ActionType code out of uint16 range: 0x" + Integer.toHexString(code));
        }
        for (ActionType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown ActionType code:0x" + Integer.toHexString(code));
    }

    /**
     * 判断是否为管理指令动作(0x8000-0xFFFF)
     *
     * @return
     */
    public boolean isManagementAction() {
        return (this.code & 0x8000) != 0;
    }

    /**
     * 判断是否为合约指令动作(0x0000-0x7FFF)
     *
     * @return true=合约指令,false=管理指令
     */
    public boolean isContractAction() {
        return !isManagementAction();
    }
}