package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 首款支付结果查询
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FirstPayResultQueryReq{

	@ApiModelProperty("订单号")
	private String orderId;

	public static FirstPayResultQueryReq build(String orderId) {
		return new FirstPayResultQueryReq(orderId);
	}
}
