package com.kuye.chydan.service.order.dto.req.discount;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @description:尾款营销调整
 * @author: ali.lv
 * @create: 2022/8/25 3:15 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RepayDiscountReqDto {

	/**
	 * 订单编号
	 */
	private String repayOrderId;

	/**
	 * 调整列表
	 */
	private List<DiscountListDto> discountList;
}
