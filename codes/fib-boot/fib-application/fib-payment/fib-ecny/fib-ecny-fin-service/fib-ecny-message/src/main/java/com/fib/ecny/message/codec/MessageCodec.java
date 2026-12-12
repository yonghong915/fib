package com.fib.ecny.message.codec;

import com.fib.ecny.message.header.DcepHeader;

public interface MessageCodec {
    MessageProtocol protocol();

    DecodedEnvelope decode(String rawPayload);

    <T> T readBody(String bodyXml, Class<T> bodyType);

    String readMsgId(String bodyXml);

    String encode(DcepHeader header, Object body);
}
