package com.kuye.chydan.service.channel.dto.builder;


import com.kuye.chydan.common.core.util.BeanUtils;
import com.kuye.chydan.service.channel.dto.request.WithDrawalDto;

import java.math.BigDecimal;

/**
 * @author Nemo
 * @description TODO
 * @createTime 2021/12/18 12:37
 */
public class WithdrawDtoBuilder extends WithDrawalDto {
    private WithdrawDtoBuilder() {
        super();
    }

    public static WithdrawDtoBuilder instance() {
        return new WithdrawDtoBuilder();
    }

    public WithDrawalDto build() {
        return BeanUtils.copyProperties(this, WithDrawalDto.class);
    }

    public WithdrawDtoBuilder txSN(String txSN) {
        this.setTxSN(txSN);
        return this;
    }

    public WithdrawDtoBuilder userID(String userId) {
        this.setUserID(userId);
        return this;
    }

    public WithdrawDtoBuilder bindingTxSN(String bindingTxSN) {
        this.setBindingTxSN(bindingTxSN);
        return this;
    }

    public WithdrawDtoBuilder arrivalType(String arrivalType) {
        this.setArrivalType(arrivalType);
        return this;
    }

    public WithdrawDtoBuilder amount(BigDecimal amount) {
        this.setAmount(amount.toString());
        return this;
    }

}
