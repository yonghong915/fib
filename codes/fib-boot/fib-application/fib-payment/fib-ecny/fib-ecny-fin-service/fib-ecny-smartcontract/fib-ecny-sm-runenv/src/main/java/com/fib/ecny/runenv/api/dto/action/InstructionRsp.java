package com.fib.ecny.runenv.api.dto.action;

import lombok.Builder;

@Builder
public class InstructionRsp<T> {
    private String instructionId;
    private String rejectCode;
    private String msg;
}
