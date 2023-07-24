package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description 支付订单查询—小程序
 * @Author: lvzhen
 * @Date: 2022/8/16 15:03
 */
@Data
@NoArgsConstructor
public class QueryByAppReq {

	/**
	 * 内部订单号
	 */
	@ApiModelProperty("内部订单号")
	private String orderId;

	/**
	 * 外部订单号
	 */
	@ApiModelProperty("外部订单号")
	private String outOrderId;

	@ApiModelProperty("用户号")
	private String customerId;
}
