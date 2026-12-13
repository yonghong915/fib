package com.fib.ecny.runenv.service.integration;

/**
 * 合约运行环境适配器公共基类，承接各业务域适配器共用的出站能力：指令组装与下发 ({@link #runFunctionCall})、按调用方角色构造
 * 扩展身份({@link #resolveFromExtId})、JSON入参序列化，应答判定，子类只负责把本域的业务命令翻译成 {@link FunctionCallCmd}
 */
public abstract class AbstractContractRuntimeAdapter {
}
