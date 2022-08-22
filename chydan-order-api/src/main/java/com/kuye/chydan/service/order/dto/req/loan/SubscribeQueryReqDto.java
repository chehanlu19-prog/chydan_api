package com.kuye.chydan.service.order.dto.req.loan;

import com.kuye.chydan.common.core.annotation.NotNull;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @description:订阅通知
 * @author: ali.lv
 * @create: 2022/1/7 2:55 下午
 **/
@Data
public class SubscribeQueryReqDto  {

	/**
	 * 用户ID
	 */
	@NotNull
	@ApiModelProperty(value="用户ID")
	private String customerId;

	/**
	 * 微信appid
	 */
	@NotNull
	@ApiModelProperty(value="微信appid")
	private String appId;

}
