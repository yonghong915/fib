package com.fib.ecny.message.pipeline;

import com.fib.ecny.message.InboundResult;
import com.fib.ecny.message.codec.DecodedEnvelope;
import com.fib.ecny.message.codec.MessageCodec;
import com.fib.ecny.message.context.MessageContext;
import com.fib.ecny.message.context.MessageDirection;
import com.fib.ecny.message.context.SerialContext;
import com.fib.ecny.message.dispatch.HandlerRegistry;
import com.fib.ecny.message.header.DcepHeader;
import com.fib.ecny.message.id.DcepIdGenerator;
import com.fib.ecny.message.registry.DcepMessageDefinition;
import com.fib.ecny.message.registry.DcepMessageRegistry;
import com.fib.ecny.message.spi.MessageLogStore;
import com.fib.ecny.sm.trans.chnl.TraceContext;
import com.fib.ecny.sm.trans.chnl.TraceScope;
import jakarta.validation.Validator;

import java.util.Objects;
import java.util.Optional;

public class InboundMessagePipeline {
    private final MessageCodec codec;
    private final MessageLogStore logStore;
    private final DcepMessageRegistry registry;
    private final HandlerRegistry handlers;

    public InboundMessagePipeline(MessageCodec codec, DcepMessageRegistry registry, HandlerRegistry handlers, Validator validator, MessageLogStore logStore, DcepIdGenerator idGenerator) {
        this.codec = codec;
        this.registry = registry;
        this.logStore = logStore;
        this.handlers = handlers;
    }

    public void faultResult(String rawPayload, String 系统调用失败) {

    }

    public InboundResult handle(String rawPayload, SerialContext serialContext, String tranCode) {
        //1.解码信封
        DecodedEnvelope env = codec.decode(rawPayload);
        DcepHeader header = env.header();
        String msgType = header.msgTp();
        String msgId = codec.readMsgId(env.bodyXml());
        try (TraceScope ignored = TraceContext.open(msgId)) {
            //幂等应答重放，必须早于原文类型定位，报文体解析与业务校验
            Optional<String> replayableResponse = Objects.isNull(msgId) ? Optional.empty() : logStore.findReplayableResponse(msgId, MessageDirection.INBOUND);
            if (replayableResponse.isPresent()) {
                //重复，组织报文
            }
            //定位报文类型(按报文头MsgTp路由)
            DcepMessageDefinition def = registry.require(msgType);
            //反序列化报文体为强类型
            Object body = codec.readBody(env.bodyXml(), def.bodyType());
            //交易body
            validate(body);
            //无Handler不静默，返回911
            if (!handlers.hasHandler(msgType)) {
                //String responseXml = encodeResponse(header,faultOf(header,detail));
            }
            //分发-交易身份随MessageContext交给业务层
            MessageContext ctx = new MessageContext(msgType, header, rawPayload, MessageDirection.INBOUND, serialContext, tranCode);
            handlers.dispatch(ctx, body);
            //编码同步应答：Handler 塞了应答用，否则默认会902报文
            Object resp = ctx.getResponse() != null ? ctx.getResponse() : defaultAck(header, msgId);
            Object finalResp = fillResponseHeaders(body, resp, header);
            validate(finalResp);
            String responseXml = encodeResponse(header, finalResp);
            String receiveTime = "";
            InboundResult result = complete(rawPayload, header, new InboundResult(responseXml, msgType, msgId, "SUCCESS", null), receiveTime);
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private InboundResult complete(String rawPayload, DcepHeader header, InboundResult success, String receiveTime) {
        return null;
    }

    private String encodeResponse(DcepHeader header, Object finalResp) {
        return null;
    }

    private Object fillResponseHeaders(Object body, Object resp, DcepHeader header) {
        return null;
    }

    private Object defaultAck(DcepHeader header, String msgId) {
        return null;
    }

    private void validate(Object body) {
    }
}
