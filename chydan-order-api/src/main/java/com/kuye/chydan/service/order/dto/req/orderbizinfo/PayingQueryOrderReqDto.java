package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @version 1.0
 * @desc 用户订单列表查询
 * @date 2022/8/18 12:15
 */
@Data
@NoArgsConstructor
public class PayingQueryOrderReqDto {

	/**
	 * 用户id
	 */

	private String customerId;

	/**
	 * 商户号
	 */

	private String merchantId;

	/**
	 * 查询类型
	 */

	private String queryType;

	/**
	 * 当前页数
	 */

	private Integer pageNo;

	/**
	 * 查询笔数
	 */

	private Integer pageSize;
}
