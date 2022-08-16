package com.sunyard.woopay.service.order.dto.req.orderbizinfo;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description 登录时间
 * @Author: lvzhen
 * @Date: 2022/6/13 13:52
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "设备信息")
public class LoginInfo  {

	@ApiModelProperty("登录时间 格式: YYYY-MM-DD hh24:mm:ss")
	private String loginTime;

}
