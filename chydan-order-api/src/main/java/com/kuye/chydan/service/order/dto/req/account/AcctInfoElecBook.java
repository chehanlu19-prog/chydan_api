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

package com.kuye.chydan.service.order.dto.req.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 电子账簿信息表
 *
 * @author daoq.c
 * @date 2021-11-23 21:25:41
 */
@Data

public class AcctInfoElecBook{
private static final long serialVersionUID = 1L;

    /**
     * 电子账簿号
     */
    @ApiModelProperty(value="电子账簿号")
    private String bookNo;
    /**
     * 电子账簿名称
     */
    @ApiModelProperty(value="电子账簿名称")
    private String bookName;
    /**
     * 电子账簿类型
     */
    @ApiModelProperty(value="电子账簿类型")
    private String bookType;
    /**
     * 主体账户号
     */
    @ApiModelProperty(value="主体账户号")
    private String acctNo;
    /**
     * 电子账簿总额
     */
    @ApiModelProperty(value="电子账簿总额")
    private BigDecimal totalAmt;
    /**
     * 电子账簿冻结余额
     */
    @ApiModelProperty(value="电子账簿冻结余额")
    private BigDecimal freezeAmt;
    /**
     * 电子账簿可用余额
     */
    @ApiModelProperty(value="电子账簿可用余额")
    private BigDecimal usableAmt;
    /**
     * 电子账簿在途余额
     */
    @ApiModelProperty(value="电子账簿在途余额")
    private BigDecimal pendAmt;
    /**
     * 币种
     */
    @ApiModelProperty(value="币种")
    private String currency;
    /**
     * 电子账簿生效时间
     */
    @ApiModelProperty(value="电子账簿生效时间")
    private LocalDateTime effectTime;
    /**
     * 电子账簿失效时间
     */
    @ApiModelProperty(value="电子账簿失效时间")
    private LocalDateTime invalidTime;
    /**
     * 电子账簿状态
     */
    @ApiModelProperty(value="电子账簿状态")
    private String status;
    /**
     * 删除标记
     */
    @ApiModelProperty(value="删除标记")
    private String deletedFlag;
    /**
     * 更新标识
     */
    @ApiModelProperty(value="更新标识")
    private String updatedFlag;
    /**
     * 创建时间
     */
    @ApiModelProperty(value="创建时间")
    private LocalDateTime createdTime;
    /**
     * 修改时间
     */
    @ApiModelProperty(value="修改时间")
    private LocalDateTime updatedTime;
    }
