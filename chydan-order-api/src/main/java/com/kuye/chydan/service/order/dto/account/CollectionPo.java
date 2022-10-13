package com.kuye.chydan.service.order.dto.account;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author hwx
 * @description 汇总po
 * @createTime 2022/10/13 16:51
 */
@Data
public class CollectionPo {

    /**
     * 汇总笔数
     */
    private int count;

    /**
     * 汇总金额
     */
    private BigDecimal sumAmt;
}
