package com.fib.ecny.sdk.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum VMErrorCode {
   SUCCESS(1,"成功");
    private final Integer code;
    private final String msg;
}
