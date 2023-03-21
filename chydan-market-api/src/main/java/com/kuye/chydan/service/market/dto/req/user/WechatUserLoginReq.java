package com.kuye.chydan.service.market.dto.req.user;


import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author taoye
 * @description 微信静默登录
 * @date 2023-02-20 14:30
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WechatUserLoginReq implements Serializable {

	private static final long serialVersionUID = 5527708819281197046L;
	@ApiModelProperty("小程序用户信息加密code")
	private String code;




}

