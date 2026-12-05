package com.fib.ecny.runenv.enums;

import cn.hutool.extra.spring.SpringUtil;

public class CspUtils {
    private static CspTemplate template(){
        return SpringUtil.getBean(CspTemplate.class);
    }

    public static byte[] download(String bucketName, String codeFileUrl) {
        return template().download(bucketName,codeFileUrl);
    }
}
