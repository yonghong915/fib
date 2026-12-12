package com.fib.ecny.trans.handler;

import cn.hutool.core.lang.Opt;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum CallPath {
    ESER("", "");
    private String code;
    private String desc;

    public static Opt<Object> fromCode(String callPath) {
        return null;
    }
}
