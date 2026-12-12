package com.fib.ecny.message.codec;

import com.fib.ecny.message.header.DcepHeader;
import lombok.Builder;

@Builder
public record DecodedEnvelope(DcepHeader header, String bodyXml) {

}
