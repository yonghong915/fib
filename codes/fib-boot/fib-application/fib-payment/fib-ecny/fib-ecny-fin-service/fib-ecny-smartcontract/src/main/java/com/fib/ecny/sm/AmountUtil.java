package com.fib.ecny.sm;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class AmountUtil {
    public static BigDecimal fenToYuan(long fen) {
        return BigDecimal.valueOf(fen).movePointLeft(2);
    }

    public static long yuanToFen(BigDecimal yuan) {
        if (Objects.isNull(yuan)) {
            throw new IllegalArgumentException("金额不能为 null");
        }
        return yuan.setScale(2, RoundingMode.HALF_UP).movePointRight(2).longValueExact();
    }
}
