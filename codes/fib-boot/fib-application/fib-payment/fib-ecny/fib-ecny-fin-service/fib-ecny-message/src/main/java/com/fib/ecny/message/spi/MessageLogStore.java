package com.fib.ecny.message.spi;

import com.fib.ecny.message.context.MessageDirection;

import java.util.Optional;

public class MessageLogStore {
    public Optional<String> findReplayableResponse(String msgId, MessageDirection direction) {
        return null;
    }
}
