package com.kuye.chydan.service.order.dto.common;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

/**
 * @description:
 * @author: ali.lv
 * @create: 2022/8/16 4:11 下午
 **/
@Getter
@Builder
public class DiscountAmount {

	/**
	 * 金额
	 */
	private String amount;

	/**
	 * 币种
	 */
	private String currency;
}
