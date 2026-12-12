package com.fib.ecny.message.pipeline;

import com.fib.ecny.message.codec.MessageCodec;
import com.fib.ecny.message.id.DcepIdGenerator;
import com.fib.ecny.message.registry.DcepMessageRegistry;
import com.fib.ecny.message.spi.MessageLogStore;
import com.fib.ecny.message.spi.MessageTransport;
import jakarta.validation.Validator;

public class OutboundMessagePipeline {
    public OutboundMessagePipeline(MessageCodec codec, DcepMessageRegistry registry, Validator validator, MessageLogStore logStore, MessageTransport messageTransport, DcepIdGenerator idGenerator, String orgCode) {

    }

    void send(Object body, String receiver) {
    }
}
