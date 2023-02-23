package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author hanlu.che
 * @date 2023/2/22 21:27
 */
@Data
@NoArgsConstructor
public class MerchantOrderCloseReqDto {

	/**
	 * 内部订单号
	 */
	private String orderId;

	/**
	 * 外部订单号
	 */
	private String outOrderId;

	/**
	 * 商户ID
	 */
	private String merchantId;
}
