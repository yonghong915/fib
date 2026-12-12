package com.fib.ecny.message;

public record InboundResult(String responseXml, String msgType, String msgId, String rspCode, String rspMsg) {
}
