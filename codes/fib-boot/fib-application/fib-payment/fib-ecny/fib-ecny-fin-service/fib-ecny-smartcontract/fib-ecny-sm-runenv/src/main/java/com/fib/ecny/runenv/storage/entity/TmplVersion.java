package com.fib.ecny.runenv.storage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;

@Data
@TableName("tqz_tmpl_vrsn")
public class TmplVersion {
    private String codeFileUrl;
    private String codeFileAddr;
}
