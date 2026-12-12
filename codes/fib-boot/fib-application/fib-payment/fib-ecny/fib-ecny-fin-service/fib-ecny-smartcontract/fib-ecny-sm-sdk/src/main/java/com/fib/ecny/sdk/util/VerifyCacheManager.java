package com.fib.ecny.sdk.util;

import com.fib.ecny.sdk.entity.Description;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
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

    public void setCache(String sign, VerifyCache cache) {

    }

    @AllArgsConstructor
    @Getter
    static class VerifyCache {
        private byte[] wasmCode;
        private Description desc;
        private String signExpire;
        private String signHash;
        private String descriptionHash;

        public VerifyCache(byte[] wasmCode, byte[] description, Description desc, LocalDateTime signExpire, String signHash, String descriptionHash) {

        }
    }

    private static class Holder {
        static final VerifyCacheManager INSTANCE = new VerifyCacheManager();
    }
}
