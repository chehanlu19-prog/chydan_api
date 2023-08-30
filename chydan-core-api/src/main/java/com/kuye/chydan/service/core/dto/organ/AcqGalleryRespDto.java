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

import java.time.LocalDateTime;

/**
 * 收单通道
 *
 * @author li.xiang
 * @date 2023-08-17 11:20:04
 */
@Data
@ApiModel(value = "收单通道")
public class AcqGalleryRespDto {

	/**
	 * 通道编号
	 */
	@ApiModelProperty(value="通道编号")
	private String galleryId;
	/**
	 * 通道名称
	 */
	@ApiModelProperty(value="通道名称")
	private String galleryName;

	/**
	 * 通道状态
	 */
	@ApiModelProperty(value="通道状态")
	private String status;

	/**
	 * 通道生效时间
	 */
	@ApiModelProperty(value="通道生效时间")
	private LocalDateTime galleryEffectTime;
	/**
	 * 通道失效时间
	 */
	@ApiModelProperty(value="通道失效时间")
	private LocalDateTime galleryInvalidTime;
	/**
	 * 删除标记
	 */
	@ApiModelProperty(value="删除标记")
	private String deletedFlag;

	/**
	 * 创建人
	 */
	@ApiModelProperty(value="创建人")
	private String createdBy;

	/**
	 * 更新人
	 */
	@ApiModelProperty(value="更新人")
	private String updatedBy;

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

	/**
	 * 备注
	 */
	@ApiModelProperty(value="备注")
	private Object remark;

}
