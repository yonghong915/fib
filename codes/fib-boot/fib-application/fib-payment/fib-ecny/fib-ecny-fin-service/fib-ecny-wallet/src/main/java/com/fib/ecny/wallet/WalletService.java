package com.fib.ecny.wallet;

import cn.hutool.core.util.StrUtil;
import com.fib.ecny.base.dto.wallet.TqaWalletTranDetailDto;
import com.fib.ecny.base.dto.wallet.WalletInfoDto;
import com.fib.ecny.base.util.ValidatorUtils;
import com.fib.ecny.wallet.service.dcep.BindCardDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service("walletService")
public class WalletService {
    private final ITqaWalletTranDetailService tqaWalletTranDetailService;

    private final WalletInfoComp walletInfoComp;

    public WalletService(ITqaWalletTranDetailService tqaWalletTranDetailService, WalletInfoComp walletInfoComp) {
        this.tqaWalletTranDetailService = tqaWalletTranDetailService;
        this.walletInfoComp = walletInfoComp;
    }

    public int saveWallet(WalletInfoDto walletInfoDto) {
        TqaWalletTranDetailDto tqaWalletTranDetailDto = new TqaWalletTranDetailDto();
        ValidatorUtils.validate(tqaWalletTranDetailDto);
        int affectedRows = tqaWalletTranDetailService.saveTqaWalletTranDetail(tqaWalletTranDetailDto);
        int rows = walletInfoComp.saveWalletInfo(walletInfoDto);
        Optional<WalletInfoDto> ss = walletInfoComp.getWalletInfo(walletInfoDto);
        ss.ifPresent(val -> System.out.println(val.getEcnyCustNo()));
        return rows;
    }

    public List<String> updateBindCardOrder(String ecnyCustNo, String walletId, String cardNo) {
        List<BindCardDto> bindcardList = new ArrayList<BindCardDto>();
        boolean existMnFlag1 = bindcardList.stream().anyMatch(data -> StrUtil.equals(data.getMnlFlag(), MnlFlagEnum.MNL1.getCode()));
        List results;
        if (existMnFlag1) {
            bindcardList.forEach(data -> data.setMnlFlag(MnlFlagEnum.MNL1.getCode()));
            //TqwWalletBindcardDomain
            results = bindcardList.stream().sorted(Comparator.comparing(BindCardDto::getCardOrder)).toList();
        } else {
            results = bindcardList.stream().sorted(Comparator.comparing((bindCardDto) -> StrUtil.equals(bindCardDto.getInoutPayFlag(), InoutPayFlagEnum.INOUTPAY1.getCode()) ? 0 : 1)
                    .thenComparing(BindCardDto::getLastTranTm, Comparator.nullsLast(Comparator.reverseOrder()))).toList();
        }
        return results;
    }
}