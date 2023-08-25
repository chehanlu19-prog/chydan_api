/*
 *    Copyright (c) 2018-2025, woopay All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: woopay
 */

package com.kuye.chydan.service.order.dto.resp.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 电子账簿
 *
 * @author chydan
 * @date 2022-08-15 12:28:09
 */
@Data
public class AcctBookInfoResp {

    private static final long serialVersionUID = 1L;

    /**
     * 电子账簿号，业务主键
     */
    @ApiModelProperty(value="电子账簿号，业务主键")
    private String bookNo;

    /**
     * 电子账簿号，业务主键
     */
    @ApiModelProperty(value="电子账簿名称")
    private String bookName;

    /**
     * 电子账簿类型：BOOK_BALANCE - 余额账薄BOOK_FREEZE - 冻结账薄BOOK_ON - 在途账薄BOOK_CHARGE - 手续费账薄BOOK_FEE - 服务费账薄BOOK_MKT - 营销账薄BOOK_MKT_IN - 营销占用账薄
     */
    @ApiModelProperty(value="电子账簿类型：BOOK_BALANCE - 余额账薄BOOK_FREEZE - 冻结账薄BOOK_ON - 在途账薄BOOK_CHARGE - 手续费账薄BOOK_FEE - 服务费账薄BOOK_MKT - 营销账薄BOOK_MKT_IN - 营销占用账薄")
    private String bookType;

    /**
     * 主体账户号
     */
    @ApiModelProperty(value="主体账户号")
    private String acctNo;

    /**
     * 金额
     */
    @ApiModelProperty(value="金额")
    private BigDecimal usableAmt;

    /**
     * 1- 删除0 - 未删除, default 0
     */
    @ApiModelProperty(value="1- 删除0 - 未删除, default 0")
    private String deletedFlag;

    /**
     * createdTime
     */
    @ApiModelProperty(value="createdTime")
    private LocalDateTime createdTime;

    /**
     * updatedTime
     */
    @ApiModelProperty(value="updatedTime")
    private LocalDateTime updatedTime;

    /**
     * 机构id
     */
    @ApiModelProperty(value="机构id")
    private String organId;

    /**
     * type
     */
    @ApiModelProperty(value="type")
    private String type;

    /**
     * name
     */
    @ApiModelProperty(value="name")
    private String name;

    /**
     * name
     */
    @ApiModelProperty(value="name")
    private String autoBankCard;

    /**
     * name
     */
    @ApiModelProperty(value="name")
    private String autoWithdraw;

    /**
     * name
     */
    @ApiModelProperty(value="name")
    private BigDecimal nonWithdrawAmt;
}
