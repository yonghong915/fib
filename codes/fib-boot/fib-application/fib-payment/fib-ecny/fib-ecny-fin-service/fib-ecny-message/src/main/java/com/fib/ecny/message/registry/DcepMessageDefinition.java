package com.fib.ecny.message.registry;

public record DcepMessageDefinition(String msgType, String rootElement, Class<?> bodyType) {
}
