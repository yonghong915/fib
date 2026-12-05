package com.fib.ecny.runenv.api.dto.action;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InstructionReq<T> {
    private Integer actionType;
    private String instructionId;
    private T actionReq;
}
