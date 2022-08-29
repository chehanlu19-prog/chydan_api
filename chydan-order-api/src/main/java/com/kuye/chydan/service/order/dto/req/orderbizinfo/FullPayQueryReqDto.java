package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc 全额支付结果查询
 * @date 2022/8/29 9:28
 */
@Data
public class FullPayQueryReqDto {
	/**
	 * 内部订单号
	 */
	@ApiModelProperty(value = "订单号")
	private String orderId;
}
