package com.fib.ecny.runenv.storage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("tqz_tpl_info")
public class ContractTemplate implements Serializable {
    private String templateId;
    private String templateName;
    private String version;
    private Integer type;
    private byte[] code;
    private byte[] description;
    private byte[] sign;
    private Object ctrlObj;
}
