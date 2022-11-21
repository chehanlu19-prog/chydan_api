package com.kuye.chydan.service.order.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description
 * @date 2022-11-16 18:03
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryMchDisRespDto {

	private String orderId;
	private String merchantDiscountAmt; //商家优惠金额
	private String merchantOrderAmt; //商家订单金额



}
