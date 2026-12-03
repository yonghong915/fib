package com.fib.ecny.sm.runenv.env.oracle.service;

import com.fib.ecny.sm.enums.OracleType;
import com.fib.ecny.sm.runenv.env.context.CmdContext;
import com.fib.ecny.sm.runenv.env.oracle.handler.OracleQueryHandler;
import com.fib.ecny.sm.runenv.env.sdk.env.OracleResult;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@AllArgsConstructor
public class OracleServiceImpl implements OracleService, InitializingBean {
    private final ApplicationContext applicationContext;
    private final Map<OracleType, OracleQueryHandler> handlerMap = new HashMap<>();

    @Override
    public OracleResult query(CmdContext cmdContext, String runCtxId, long type, byte[] input) {
        OracleType oracleType = OracleType.fromCode(type);

        OracleQueryHandler handler = handlerMap.get(oracleType);

        return handler.query(cmdContext, runCtxId, input);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        Map<String, OracleQueryHandler> beans = applicationContext.getBeansOfType(OracleQueryHandler.class);
        for (OracleQueryHandler handler : beans.values()) {
            handlerMap.put(handler.getOracleType(), handler);
            log.info("Registered OracleQueryHandler for type:{}", handler.getOracleType());
        }
    }
}
