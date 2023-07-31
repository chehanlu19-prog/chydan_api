package com.kuye.chydan.service.order.dto.req.discount;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @description:首款营销调整
 * @author: ali.lv
 * @create: 2022/8/25 3:15 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PayDiscountReqDto {

	/**
	 * 订单编号
	 */
	private String orderId;

	/**
	 * 客户编号
	 */
	private String customerId;

	/**
	 * 调整列表
	 */
	private List<DiscountListDto> discountList;
}
