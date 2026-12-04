package com.fib.ecny.runenv.api.dto.action;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InstructionReq<T> {
    private Integer actionType;

}
