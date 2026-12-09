package com.fib.ecny.common.util;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class GzipUtils {
    public static String compressToBase64(String json) {
       return Base64.getEncoder().encodeToString("".getBytes(StandardCharsets.UTF_8));
    }
}
