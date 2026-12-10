package com.fib.ecny.sdk.entity;

import cn.hutool.setting.yaml.YamlUtil;
import com.fib.ecny.sdk.VM;
import lombok.Data;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Set;

@Data
public class Description {
    private String syntax;
    private Contract contract;
    private VM vm;
    private Set<Api> api;
    private List<Env> env;
    private Set<Oracle> oracle;
    private ProdPara prodPara;

    public static Description parse(byte[] bytes) {
        return YamlUtil.load(new ByteArrayInputStream(bytes), Description.class);
    }

    private class Contract {

    }

    private class Api {

    }

    private class Env {

    }

    private class Oracle {

    }

    private class ProdPara {
    }
}
