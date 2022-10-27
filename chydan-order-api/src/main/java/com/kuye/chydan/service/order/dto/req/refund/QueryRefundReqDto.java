package com.kuye.chydan.service.order.dto.req.refund;

import lombok.Data;

/**
 * Description:退款订单查询（新商家）
 * User: li.xiang
 * Date:2022/10/27 10:29
 */
@Data
public class QueryRefundReqDto {

	/**
	 * 外部退款订单号
	 */
	private String outRefundOrderId;
	/**
	 * 平台退款订单号
	 */
	private String refundOrderId;


}
