package com.fib.ecny.runenv.api.dto.action;

import lombok.AllArgsConstructor;
import lombok.Getter;

public interface ErrorCode {

    @AllArgsConstructor
    @Getter
    enum DCEP {
        SUCCESS("PR00", "成功");
        private final String code;
        private final String desc;
    }
}
