package com.fib.ecny.message.codec;

import com.fib.ecny.message.header.DcepHeader;

public class JacksonJsonMessageCodec implements MessageCodec {
    @Override
    public MessageProtocol protocol() {
        return MessageProtocol.JSON;
    }

    @Override
    public DecodedEnvelope decode(String rawPayload) {
        return null;
    }

    @Override
    public <T> T readBody(String bodyXml, Class<T> bodyType) {
        return null;
    }

    @Override
    public String readMsgId(String bodyXml) {
        return "";
    }

    @Override
    public String encode(DcepHeader header, Object body) {
        return "";
    }
}
