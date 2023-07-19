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

package com.kuye.chydan.service.core.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 客户登录信息流水表
 *
 * @author pigx code generator
 * @date 2023-05-04 16:10:39
 */
@Data
public class CustLoginLogDto  {

    private static final long serialVersionUID = 1L;


    /**
     * 客户号
     */
    private String customerId;

    /**
     * 来源;"WX_APP - 微信小程序 APP  -APP WEB - 网页"
     */
    private String source;

    /**
     * 登录时间
     */
    private LocalDateTime loginTime;

    /**
     * 登录ip地址
     */
    private String loginIp;

    /**
     * 登录描述
     */
    private String loginAgent;

    /**
     * 设备品牌
     */
    private String brand;

    /**
     * 操作系统
     */
    private String operateSystem;

    /**
     * 设备型号
     */
    private String model;


}
