package com.fib.ecny.runenv.storage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 运行环境交易流水表
 */
@Data
@TableName("tqz_transaction")//tqz_env_trans_serial
public class Transaction {
    private String ctrctTmplId;
}
