package com.kuye.chydan.service.market.dto.resp.user;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author taoye
 * @description 微信小程序获取token响应体
 * @date 2023-02-20 15:07
 */
@Data
public class UserLoginResp implements Serializable {


	private static final long serialVersionUID = 5527708819281197146L;
	@ApiModelProperty(value="主键")
	private Long id;

	/**
	 * 用户号
	 */
	@ApiModelProperty(value="用户号")
	private String userId;

	/**
	 * 用户名称
	 */
	@ApiModelProperty(value="用户名称")
	private String userName;


	@ApiModelProperty(value="手机号")
	private String userPhone;

	/**
	 * 身份证号
	 */
	@ApiModelProperty(value="身份证号")
	private String idCard;

	/**
	 * 微信openid
	 */
	@ApiModelProperty(value="微信openid")
	private String wxOpenid;


	@ApiModelProperty(value="appId")
	private String appid;

	/**
	 * 认证状态
	 */
	@ApiModelProperty(value="认证状态")
	private String authStatus;

	/**
	 * 状态
	 */
	@ApiModelProperty(value="状态")
	private String status;

	/**
	 * token
	 */
	@ApiModelProperty(value="token")
	private String token;

	/**
	 * 员工号
	 */
	@ApiModelProperty(value="员工号")
	private String employeeId;

}
