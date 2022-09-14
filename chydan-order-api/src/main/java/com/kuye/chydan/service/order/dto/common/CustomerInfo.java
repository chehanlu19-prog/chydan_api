package com.kuye.chydan.service.order.dto.common;

import lombok.*;

/**
 * @description:客户信息
 * @author: ali.lv
 * @create: 2022/8/16 4:10 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerInfo {

	/**
	 * 客户ID
	 */
	private String customerId;

	/**
	 * 客户名称
	 */
	private String customerName;
	/**
	 * 客户名称
	 */
	private String customerPhone;
}
