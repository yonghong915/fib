package com.fib.ecny.sm.runenv.env;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContractWallet {
    private String walletId;
    private String mainWalletId;
    private String mainWalletNm;
    private String subWalletId;
}
