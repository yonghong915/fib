package com.fib.ecny.base.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Data;

@Data
@JacksonXmlRootElement(localName = "Envelope",namespace = "http://schemas.xmlsoap.org/soap/envelope/")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DcepRequest<T> {
    @JacksonXmlProperty(localName = "Header")
    private DcepHeader dcepHeader;

    @JacksonXmlProperty(localName = "Body",namespace = "http://schemas.xmlsoap.org/soap/envelope/203023")
    private T body;
}
