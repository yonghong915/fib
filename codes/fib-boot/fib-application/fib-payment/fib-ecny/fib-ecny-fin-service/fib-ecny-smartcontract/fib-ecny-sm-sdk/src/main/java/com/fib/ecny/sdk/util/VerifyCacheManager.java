package com.fib.ecny.sdk.util;

import com.fib.ecny.sdk.entity.Description;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

public class VerifyCacheManager {
    private static Map<String, VerifyCache> verifyMap = null;

    private VerifyCacheManager() {
    }

    static VerifyCacheManager getInstance(int maxCachedNum) {
        verifyMap = new LinkedHashMap<>(maxCachedNum);
        return Holder.INSTANCE;
    }

    VerifyCache getCache(String sign) {
        return verifyMap.get(sign);
    }

    @AllArgsConstructor
    @Getter
    class VerifyCache {
        private byte[] wasmCode;
        private Description desc;
        private String signExpire;
        private String signHash;
        private String descriptionHash;

    }

    private static class Holder {
        static final VerifyCacheManager INSTANCE = new VerifyCacheManager();
    }
}
