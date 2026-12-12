package com.fib.ecny.message.header;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Data;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DcepHeader(
        @JacksonXmlProperty(localName = "Ver")
        String ver,
        @JacksonXmlProperty(localName = "SndDtTm")
        String sndDtTm,
        String msgTp,
        String msgSN,
        String sender,
        String senderLEI,
        String receiver,
        String receiverLEI,
        String signSN,
        String ncrptnSN,
        String dgtlEnvlp) {
}
