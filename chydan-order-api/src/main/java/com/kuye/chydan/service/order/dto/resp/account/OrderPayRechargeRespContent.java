package com.kuye.chydan.service.order.dto.resp.account;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Nemo
 * @description TODO
 * @createTime 2021/12/18 13:37
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPayRechargeRespContent {

    /**
     * 支付 URL
     */
    private String eBankPayURL;
}
