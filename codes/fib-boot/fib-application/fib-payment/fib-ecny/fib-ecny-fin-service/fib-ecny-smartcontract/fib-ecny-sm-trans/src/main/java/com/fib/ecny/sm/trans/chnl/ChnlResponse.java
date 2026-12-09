package com.fib.ecny.sm.trans.chnl;

import lombok.Data;

@Data
public class ChnlResponse {
    private String procSts;
    private String procCd;
    private String procInf;
    private Object msgBody;
}
