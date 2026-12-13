package com.fib.ecny.runenv.enums;

import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

import java.io.InputStream;
import java.nio.file.Path;

@Component
public class CspTemplate {
    S3Client s3 = null;
    String key = "";

    /**
     * AmazonS3下载
     *
     * @param bucketName
     * @param url
     * @return
     */
    public byte[] download(String bucketName, String url) {
        GetObjectRequest req = GetObjectRequest.builder().bucket(bucketName)
                .key(key)
                .build();
        var resp = s3.getObject(req, Path.of(url));
        return s3.getObjectAsBytes(req).asByteArray();
    }
}
