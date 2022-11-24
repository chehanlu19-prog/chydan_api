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

package com.kuye.chydan.service.order.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户授信信息表
 *
 * @author pigx code generator
 * @date 2021-11-19 16:52:07
 */
@Data
public class UserQuotaResp {

    /**
     * 编号
     */
    private Long id;
    /**
     * 类型
     */
    private String quotaType;
    /**
     * 客户号
     */
    private String customerId;
    /**
     * 客户名
     */
    private String customerName;
    /**
     * 商户编号
     */
    private String merchantId;
    /**
     * 商户名称
     */
    private String merchantName;
    /**
     * 资方编号
     */
    private String funderId;
    /**
     * 资方名称
     */
    private String funderName;
    /**
     * 授信额度
     */
    private BigDecimal creditQuota;

    /**
     * 可用额度
     */
    private BigDecimal usableQuota;

    /**
     * 冻结额度
     */
    private BigDecimal freezeQuota;

    /**
     * 临时额度
     */
    private BigDecimal tempQuota;

    /**
     * 临时额度有效期
     */
    private LocalDateTime tempQuotaExpiryDate;

    /**
     * 1- 删除0 - 未删除, default 0
     */
    private String deletedFlag;

    /**
     * createdTime
     */
    private LocalDateTime createdTime;

    /**
     * updatedTime
     */
    private LocalDateTime updatedTime;

    /**
     * 授信状态
     */
    private String creditStatus;

	private LocalDateTime startTime;

	private LocalDateTime endTime;

}
