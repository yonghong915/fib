package com.fib.ecny.runenv.storage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tqz_transaction")
public class Transaction {
    private String ctrctTmplId;
}
