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

package com.kuye.chydan.service.core.dto.organ;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 收单路由
 *
 * @author li.xiang
 * @date 2023-08-17 11:20:04
 */
@Data
@ApiModel(value = "收单路由")
public class AcqRouteRespDto{

    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ApiModelProperty(value="序号")
    private Long id;

    /**
     * 商户编号
     */
    @ApiModelProperty(value="商户编号")
    private String merchantId;

    /**
     * 收单通道编号
     */
    @ApiModelProperty(value="收单通道编号")
    private String galleryId;

    /**
     * 资金方编号
     */
    @ApiModelProperty(value="资金方编号")
    private String funderId;

    /**
     * 优先顺序
     */
    @ApiModelProperty(value="优先顺序")
    private String seque;

    /**
     * 状态
     */
    @ApiModelProperty(value="状态")
    private String status;


}
