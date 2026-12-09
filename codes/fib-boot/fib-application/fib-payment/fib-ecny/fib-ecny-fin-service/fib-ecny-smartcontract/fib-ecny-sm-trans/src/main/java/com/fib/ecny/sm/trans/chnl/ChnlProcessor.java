package com.fib.ecny.sm.trans.chnl;

import com.fib.ecny.sm.trans.serial.TranSerialIds;

public interface ChnlProcessor<T> {
    boolean recordMessageSerial();

    Class<T> bodyType();

    ChnlResponse process(ChnlRequest request, T body, TranSerialIds ids);

    String tranCode();
}
