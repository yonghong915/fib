package com.fib.ecny.controller.wallet;

import com.fib.ecny.message.InboundResult;
import com.fib.ecny.message.context.MessageContext;
import com.fib.ecny.message.context.SerialContext;
import com.fib.ecny.message.pipeline.InboundMessagePipeline;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dcep")
public class DcepEndpointController {

    private final InboundMessagePipeline inboundMessagePipeline;

    public DcepEndpointController(InboundMessagePipeline inboundMessagePipeline) {
        this.inboundMessagePipeline = inboundMessagePipeline;
    }

    /**
     *
     * @return
     */
    @GetMapping("/endpoint/{tranCode}")
    public String endpoint(@PathVariable String tranCode, @RequestBody String rawXml, HttpServletRequest request) {
        return accept(inboundMessagePipeline, rawXml, tranCode, request);
    }

    private String accept(InboundMessagePipeline pipeline, String rawPayload, String tranCode, HttpServletRequest request) {
        try {
            String msgType = "";
            MessageContext ctx = new MessageContext(msgType,new SerialContext("","",""));
            InboundResult result = pipeline.handle(rawPayload, ctx.serialContext(), tranCode);
            return null;
        } catch (Exception e) {
            //throw new RuntimeException(e);
            //组装911报文
            pipeline.faultResult(rawPayload, "系统调用失败");
        }

    }
}
