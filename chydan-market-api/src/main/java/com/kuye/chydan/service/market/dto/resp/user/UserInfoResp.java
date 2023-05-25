package com.kuye.chydan.service.market.dto.resp.user;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description 推广员信息
 * @date 2023-03-01 09:33
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoResp {

	@ApiModelProperty(value = "用户号")
	private String userId;

	/**
	 * 用户名称
	 */
	@ApiModelProperty(value = "用户名称")
	private String userName;

	/**
	 * 手机号
	 */
	@ApiModelProperty(value = "手机号")
	private String userPhone;

	/**
	 * 身份证号
	 */
	@ApiModelProperty(value = "身份证号")
	private String idCard;

	/**
	 * 微信openid
	 */
	@ApiModelProperty(value = "微信openid")
	private String wxOpenid;



	/**
	 * appId
	 */
	@ApiModelProperty(value = "appId")
	private String appid;

	/**
	 * 认证状态
	 */
	@ApiModelProperty(value = "认证状态")
	private String authStatus;

	/**
	 * 状态
	 */
	@ApiModelProperty(value = "状态")
	private String status;

	/**
	 * 员工号
	 */
	@ApiModelProperty(value="员工号")
	private String employeeId;
}
