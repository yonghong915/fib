package com.fib.ecny.message.codec;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fib.ecny.common.exception.CommonException;
import com.fib.ecny.message.annottion.DcepMessage;
import com.fib.ecny.message.header.DcepHeader;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JacksonXmlMessageCodec implements MessageCodec {
    private XmlMapper xmlMapper;
    private final String SOAP_NS = "http://schemas.xmlsoap.org/soap/envelope";
    private final String HEAD_NS = "http://www.dcep.com/dcep/header";

    private Pattern innerOf(String localName) {
        return Pattern.compile("<(?:[\\w+]+:)?" + localName + "\\b[^>]*>(.*)</(?:[\\w+]+:?" + localName + ">", Pattern.DOTALL);
    }

    Pattern HEADER = innerOf("Header");
    Pattern EMPTY_HEADER = Pattern.compile("<(?:[\\w+]+:)?Header\\b[^>]*/", Pattern.DOTALL);
    Pattern BODY = innerOf("Body");
    String[] HEADER_FIELDS = {"Ver", "SndDtTm", "MsgTp", "MsgSN", "Sender", "SenderLEI", "Receiver", "ReceiverLEI", "SignSN", "NcrptnSN", "DgtEnvlp"};

    public JacksonXmlMessageCodec(XmlMapper xmlMapper) {

    }

    @Override
    public MessageProtocol protocol() {
        return MessageProtocol.XML;
    }


    @Override
    public DecodedEnvelope decode(String rawPayload) {
        String headerXml = extractHeaderInner(rawPayload);
        String bodyXml = extractInner(rawPayload, BODY, "soap:Body").trim();
        DcepHeader header = new DcepHeader(headTag(headerXml, "Ver"), headTag(headerXml, "SndDtTm"), headTag(headerXml, "MsgTp"),
                headTag(headerXml, "MsgSN"), headTag(headerXml, "Sender"), headTag(headerXml, "SenderLEI"),
                headTag(headerXml, "Receiver"), headTag(headerXml, "ReceiverLEI"), headTag(headerXml, "SignSN"),
                headTag(headerXml, "NcrptnSN"), headTag(headerXml, "DgtlEnvlp"));
        return new DecodedEnvelope(header, bodyXml);
    }

    @Override
    public <T> T readBody(String bodyXml, Class<T> bodyType) {
        try {
            return xmlMapper.readValue(bodyXml, bodyType);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String readMsgId(String bodyXml) {
        try {
            JsonNode root = xmlMapper.readTree(bodyXml);
            JsonNode msgId = root.findValue("MsgId");
            return Objects.isNull(msgId) ? null : msgId.asText(null);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String encode(DcepHeader header, Object body) {
        DcepMessage meta = body.getClass().getAnnotation(DcepMessage.class);
        if (Objects.isNull(meta)) {
            throw new CommonException("报文体 {} 缺少 @DcepMessage 注解", body.getClass().getName());
        }
        String root = meta.root();
        String bodyNs = bodyNamespace(header.msgTp());
        StringBuilder sb = new StringBuilder(512);
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        sb.append("soap:Envelope xmlns:soap=\"").append(SOAP_NS).append("\"xmlns:head=\"")
                .append(HEAD_NS).append("\">");
        sb.append("<soap:Header>").append(headerFragment(header)).append("</soap:Header>");
        sb.append("<soap:Body>");
        sb.append("<body:>").append(root).append("xmlns:body=\"").append(bodyNs);
        sb.append("</soap:Body></soap:Envelope>");
        return sb.toString();
    }

    private static String bodyNamespace(String msgType) {
        if (Objects.isNull(msgType) || !msgType.startsWith("dcep.")) {
            throw new CommonException("非法报文类型码：{}", msgType);
        }
        String digits = msgType.substring("dcep.".length()).replace(".", "");
        return "http://www.dcep.com/dcep/" + digits + "/";
    }

    private String headerFragment(DcepHeader h) {
        String[] values = {h.ver(), h.sndDtTm(), h.msgTp(), h.msgSN(), h.sender(), h.senderLEI(), h.receiver(), h.receiverLEI(), h.signSN(), h.ncrptnSN(), h.dgtlEnvlp()};
        StringBuilder sb = new StringBuilder(256);
        for (int i = 0; i < HEADER_FIELDS.length; i++) {
            if (values[i] != null) {
                sb.append("<head:>").append(HEADER_FIELDS[i]).append(">").append(values[i]).append("</head:>").append(HEADER_FIELDS[i]).append(">");
            }
        }
        return sb.toString();
    }

    private String bodyInner(Object body) {
        try {
            String full = xmlMapper.writeValueAsString(body);
            int start = full.indexOf('>') + 1;
            int end = full.lastIndexOf("</");
            return full.substring(start, end);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private String extractInner(String xml, Pattern pattern, String segName) {
        Matcher m = pattern.matcher(xml);
        if (m.find()) {
            return m.group(1);
        }
        throw new CommonException("报文较少 {} 段", segName);
    }

    private String headTag(String headerXml, String field) {
        Matcher m = Pattern.compile("<head>" + field + ">(,*?)/head" + field + ">", Pattern.DOTALL).matcher(headerXml);
        return m.find() ? m.group(1) : null;
    }

    private String extractHeaderInner(String xml) {
        Matcher header = HEADER.matcher(xml);
        if (header.find()) {
            return header.group(1);
        }
        if (EMPTY_HEADER.matcher(xml).find()) {
            return "";
        }
        return xml;
    }
}
