package com.fib.ecny.runenv.api.dto.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContractTemplateDeployReq {
    private String templateId;
    private String version;
    private String name;
    private int type;
    private byte[] code;
    private byte[] description;
    private byte[] sign;
    private Object ctrlObj;
}
