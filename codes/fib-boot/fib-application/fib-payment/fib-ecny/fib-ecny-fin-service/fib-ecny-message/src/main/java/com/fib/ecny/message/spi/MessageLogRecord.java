package com.fib.ecny.message.spi;

import com.fib.ecny.message.codec.MessageProtocol;
import com.fib.ecny.message.context.MessageDirection;

/**
 * 报文流水记录
 */
public record MessageLogRecord(String msgDt, String msgType, String msgId, String msgSN, MessageDirection direction,
                               String requestBody, String responseBody, MessageProtocol protocol,
                               String processStatus, String errorMsg, String sendTime, String receiveTime) {
}
