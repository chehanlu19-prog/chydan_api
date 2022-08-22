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

package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通知消息接收人员信息表
 *
 * @author pigx code generator
 * @date 2022-03-01 08:59:58
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "通知消息接收人员信息表")
public class UserInfo {

    /**
     * 用户号
     */
    @ApiModelProperty(value="用户号")
    private String userId;

    /**
     * 用户名
     */
    @ApiModelProperty(value="用户名")
    private String userName;

    /**
     * 用户类型 1-收件人 2-抄送人
     */
    @ApiModelProperty(value="用户类型 1-收件人 2-抄送人")
    private String userType;

	/**
	 * 电话号码
	 */
	@ApiModelProperty(value="电话号码")
	private String phone;

	/**
	 * 邮箱地址
	 */
	@ApiModelProperty(value="邮箱地址")
	private String email;

	/**
	 * 接收网络通知网址
	 */
	@ApiModelProperty(value="接收网络通知网址")
	private String webUrl;


}
