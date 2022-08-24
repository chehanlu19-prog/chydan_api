package com.kuye.chydan.service.order.dto.common;

import lombok.*;

/**
 * @description:优惠信息
 * @author: ali.lv
 * @create: 2022/8/16 4:11 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DiscountInfo {
	/**
	 * 调整编号
	 */
	private String id;
	/**
	 * 营销名称
	 */
	private String displayName;

	/**
	 * 营销金额
	 */
	private DiscountAmount discountAmount;
}
