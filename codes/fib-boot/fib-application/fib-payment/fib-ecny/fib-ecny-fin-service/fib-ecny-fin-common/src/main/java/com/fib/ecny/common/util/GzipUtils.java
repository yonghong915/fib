package com.fib.ecny.common.util;

import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

@Slf4j
public class GzipUtils {

    /**
     * GZIP 压缩后Base64编码
     *
     * @param json
     * @return
     */
    public static String compressToBase64(String str) {
        if (Objects.isNull(str) || str.isEmpty()) {
            return str;
        }
        try (ByteArrayOutputStream byteArrayInputStream = new ByteArrayOutputStream(str.length());
             GZIPOutputStream gzip = new GZIPOutputStream(byteArrayInputStream)) {
            byte[] inputBytes = str.getBytes(StandardCharsets.UTF_8);
            gzip.write(inputBytes);
            gzip.finish();
            return Base64.getEncoder().encodeToString(byteArrayInputStream.toByteArray());
        } catch (IOException e) {
            log.error("Compress str error", e);
            return null;
        }
    }

    public static String decompressFromBase64(String base64) {
        if (Objects.isNull(base64) || base64.isEmpty()) {
            return base64;
        }
        try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(base64)))) {
            return new String(gzip.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            log.error("Decompress str error", e);
            return null;
        }
    }

}
