package com.fib.ecny.sm.trans.chnl;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

@Data
public class ChnlRequest {
    private String glSeqNo;
    private String chnlSeqNo;
    private String tranCode;
    private String chnlNo;
    private String chnlDt;
    private String chnlTm;
    private String reqAddr;
    private JsonNode msgBody;
}
