package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import lombok.Data;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 15:03
 */
@Data
public class QueryByAppReq {

	/**
	 * 内部订单号
	 */
	private String orderId;

	/**
	 * 外部订单号
	 */
	private String outOrderId;
}
