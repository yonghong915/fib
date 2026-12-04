package com.fib.ecny.runenv.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum OracleType {
    TIMESTAMP(0x0000000001L, "时间戳");
    private final long code;
    private final String desc;

    public static OracleType fromCode(long type) {
        return null;
    }
}
