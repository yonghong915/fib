package com.fib.ecny.common.util;

import cn.hutool.extra.spring.SpringUtil;

public class AppUtils {
    private static AppConfig appConfig = SpringUtil.getBean(AppConfig.class);

    public static String orgCode() {
        return appConfig.getOrgCode();
    }

    public static String orgId() {
        return appConfig.getOrgId();
    }

    public static String getDcepEnv() {
        return appConfig.getDcepEnv();
    }
}
