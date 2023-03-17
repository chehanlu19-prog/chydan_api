package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import com.kuye.chydan.service.order.dto.common.CustomerInfo;
import com.kuye.chydan.service.order.dto.common.DeviceInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商城下单
 * @author chydan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderByMallReq {

	private OrderInfo orderInfo;
	private CustomerInfo customerInfo;
	private MerchantInfo merchantInfo;
	private DeviceInfo deviceInfo;


}
