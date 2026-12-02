package com.fib.ecny.sm;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/**
 * 扩展ID工具类
 * <p>
 * ext_id 固定长度80字节，格式：8Byte ID类型|8Byte ID子类型|64Byte ID类型
 * </p>
 */
public class ExtIdUtils {
    private ExtIdUtils() {
    }

    /**
     * 从 extId提取钱包ID
     * ext_id 固定长度80字节，格式：8Byte ID类型|8Byte ID子类型|64Byte ID类型
     * 后64字节对应合约钱包ID
     *
     * @param extId 扩展ID字节数组
     * @return 提取的钱包ID
     */
    public static String extractWalletId(byte[] extId) {
        if (null == extId || extId.length < 80) {
            return null;
        }
        byte[] walletIdBytes = Arrays.copyOfRange(extId, 16, 80);
        int len = walletIdBytes.length;
        while (len > 0 && walletIdBytes[len - 1] == 0) {
            len--;
        }
        if (len == 0) {
            return null;
        }
        return new String(walletIdBytes, 0, len, StandardCharsets.UTF_8);
    }

    /**
     * 构建80字节的extId
     *
     * @param walletId 钱包ID
     * @return 80字节的extId字节数组
     */
    public static byte[] buildExtId(String walletId) {
        byte[] extId = new byte[80];
        byte[] walletIdBytes = walletId.getBytes(StandardCharsets.UTF_8);
        System.arraycopy(walletIdBytes, 0, extId, 16, Math.min(walletIdBytes.length, 64));
        return extId;
    }

    static void main() {
        System.out.println(extractWalletId(buildExtId("34242242424242242")));
    }
}
