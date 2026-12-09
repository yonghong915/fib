package com.fib.ecny.controller.wallet;

import com.fib.ecny.sm.trans.chnl.ChnlDispatchService;
import com.fib.ecny.sm.trans.chnl.ChnlRequest;
import com.fib.ecny.sm.trans.chnl.ChnlResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chnl")
public class ChnlEndpointController {
    private final ChnlDispatchService chnlDispatchService;

    public ChnlEndpointController(ChnlDispatchService chnlDispatchService) {
        this.chnlDispatchService = chnlDispatchService;
    }

    @PostMapping("/endpoint")
    ChnlResponse endpoint(@RequestBody ChnlRequest request) {
       return chnlDispatchService.dispatch(request);
    }
}
