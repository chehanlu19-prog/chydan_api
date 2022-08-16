package com.sunyard.woopay.service.order.dto.req.orderbizinfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 13:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MerchantInfo  {

	private String merchantId;
	private String appId;
	private String returnUrl;
	private String cancelUrl;
	private String notifyUrl;
	private StoreInfo storeInfo;

}
