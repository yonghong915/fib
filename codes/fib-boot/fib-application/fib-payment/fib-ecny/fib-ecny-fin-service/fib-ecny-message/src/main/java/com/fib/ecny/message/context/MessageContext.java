package com.fib.ecny.message.context;

import com.fib.ecny.message.header.DcepHeader;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
public class MessageContext {
    private String msgType;
    private DcepHeader header;
    private String rawPayload;
    private MessageDirection direction;
    public SerialContext serialContext;
    private String tranCode;
    private Object response;

    public MessageContext(String msgType, DcepHeader header, String rawPayload, MessageDirection messageDirection, SerialContext serialContext, String tranCode) {
        
    }

//
//    public MessageContext(String msgType, DcepHeader header, String rawPayload, String inbound, SerialContext serialContext, String tranCode) {
//
//    }
//
//    public SerialContext serialContext() {
//        return null;
//    }
}
