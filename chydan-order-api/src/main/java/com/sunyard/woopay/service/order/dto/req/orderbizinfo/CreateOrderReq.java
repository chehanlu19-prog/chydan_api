package com.sunyard.woopay.service.order.dto.req.orderbizinfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 创建订单
 * @author chydan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderReq  {

	private OrderInfo orderInfo;
	private CustomerInfo customerInfo;
	private MerchantInfo merchantInfo;


}
