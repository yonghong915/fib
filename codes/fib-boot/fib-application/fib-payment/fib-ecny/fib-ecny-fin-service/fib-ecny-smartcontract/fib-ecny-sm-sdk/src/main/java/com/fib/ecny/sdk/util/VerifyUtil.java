package com.fib.ecny.sdk.util;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.fib.ecny.sdk.VmEnvInterface;
import com.fib.ecny.sdk.config.VmSDKConfig;
import com.fib.ecny.sdk.entity.Description;
import com.fib.ecny.sdk.enums.VMErrorCode;
import com.fib.ecny.sdk.exception.VmSdkException;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class VerifyUtil {
    private VmSDKConfig vmSDKConfig;

    public static void verifyParams(String runCtxId, byte[] wasmCode, byte[] description, String sign, String funcName, VmEnvInterface vmEnvImpl) {
        //8MB
        Assert.notNull(wasmCode, () -> new VmSdkException(VMErrorCode.SUCCESS));
        Assert.isTrue(wasmCode.length > 0 && wasmCode.length <= 8388608, () -> new VmSdkException(VMErrorCode.SUCCESS));


        //1MB
        Assert.notNull(description, () -> new VmSdkException(VMErrorCode.SUCCESS));
        Assert.isTrue(description.length > 0 && description.length <= 1048576, () -> new VmSdkException(VMErrorCode.SUCCESS));

        Assert.notEmpty(sign, () -> new VmSdkException(VMErrorCode.SUCCESS));

        Assert.notEmpty(runCtxId, () -> new VmSdkException(VMErrorCode.SUCCESS));
        Assert.isTrue(runCtxId.length() > 0 && runCtxId.length() <= 64, () -> new VmSdkException(VMErrorCode.SUCCESS));

        if (StrUtil.isNotEmpty(funcName)) {
            Assert.isTrue(funcName.length() > 0 && funcName.length() <= 63, () -> new VmSdkException(VMErrorCode.SUCCESS));
        }
    }

    public static Description verifySecurity(byte[] wasmCode, byte[] description, String sign) {
        VerifyCacheManager verifyCacheManager = VerifyCacheManager.getInstance(this.vmSDKConfig.getMaxCachedNum() <= 0 ? 256 : this.vmSDKConfig.getMaxCachedNum() * 4);
        VerifyCacheManager.VerifyCache cache = verifyCacheManager.getCache(sign);
        Description desc = cache.getDesc();
        if (Objects.nonNull(desc)) {
            return desc;
        }
        desc = Description.parse(description);
        VerifyUtil.verifyContract(cache, wasmCode, description, desc);
        return desc;
    }

    private static void verifyContract(VerifyCacheManager.VerifyCache cache, byte[] wasmCode, byte[] description, Description desc) {
        if (Objects.nonNull(cache)) {
            Assert.isTrue(Arrays.equals(cache.getWasmCode(), wasmCode), () -> new VmSdkException(VMErrorCode.SUCCESS));
            //Assert.isTrue(Arrays.equals(cache.getDesc(), description), () -> new VmSdkException(VMErrorCode.SUCCESS));

        }
    }

    static void verifySign(VerifyCacheManager verifyManager, byte[] wasmCode, Description description, byte[] desc, String sign) {
        //校验签名日期是否过期
        //signHash是否与缓存中的相等
        LocalDateTime signExpire = null;
        String signHash = "";
        String descriptionHash = "";
        VerifyCacheManager.VerifyCache cache = new VerifyCacheManager.VerifyCache(wasmCode, desc,description, signExpire, signHash, descriptionHash);
        verifyManager.setCache(sign, cache);
    }

    static void verifyFuncName(String runCtxId, Description desc, String funcName) {
        Set<String> funcSet = desc.getApi().stream().map(Description.Api::getName).collect(Collectors.toSet());
        if (!funcSet.contains(funcName)) {

        }
    }
}
