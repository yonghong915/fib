package com.fib.ecny.sm.trans.chnl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fib.ecny.sm.trans.serial.TranSerialIds;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ChnlDispatchServiceImpl implements ChnlDispatchService {
    Validator validator;
    private final ProcessorRegistry processorRegistry;
    private final ObjectMapper objectMapper;

    public ChnlDispatchServiceImpl(ProcessorRegistry processorRegistry, ObjectMapper objectMapper) {
        this.processorRegistry = processorRegistry;
        this.objectMapper = objectMapper;
    }

    @Override
    public ChnlResponse dispatch(ChnlRequest request) {
        /*检验参数对象*/
        validator.validate(request);
        String glSeqNo = StrUtil.isEmpty(request.getGlSeqNo()) ? IdUtil.fastSimpleUUID() : request.getGlSeqNo();

        try (TraceScope ignored = TraceContext.open(glSeqNo)) {
            return doDispatch(request, glSeqNo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 渠道请求分发
     *
     * @param request
     * @param glSeqNo
     * @return
     */
    private ChnlResponse doDispatch(ChnlRequest request, String glSeqNo) {
        //构造交易流水上下文
        TranSerialIds ids = minitIds(request, glSeqNo);
        //根据交易码查找处理器
        ChnlProcessor<?> processor = processorRegistry.find(request.getTranCode());
        //判断是否插入流水
        boolean record = (Objects.isNull(processor) || processor.recordMessageSerial());
        if (record && !saveMessageSerial()) {
            throw new RuntimeException("");
        }
        //执行业务处理
        ChnlResponse resp = invokeProcessor(processor, request, ids);
        return resp;
    }

    private <B> ChnlResponse invokeProcessor(ChnlProcessor<B> processor, ChnlRequest request, TranSerialIds ids) {
        try {
            B body = objectMapper.treeToValue((TreeNode) request.getMsgBody(), processor.bodyType());
            return processor.process(request, body, ids);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }

    private boolean saveMessageSerial() {
        //插入tqz_message_serial/TqzMessageSerial
        return false;
    }

    private TranSerialIds minitIds(ChnlRequest request, String glSeqNo) {
        return new TranSerialIds(glSeqNo, "", "", "", "", "", "");
    }
}
