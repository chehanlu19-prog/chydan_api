package com.kuye.chydan.service.order.dto.req;

import lombok.Data;

/**
 * @author ：hwx
 * @date ：Created in 2022/8/16 16:10
 * @description：
 * @modified By：
 * @version:
 */
@Data
public class QuotaQueryReq{

	/**
	 * 额度类型：00 - 平台额度  10 - 专用额度
	 */
	private String quotaType;

	/**
	 * 客户ID
	 */
	private String userId;

	/**
	 * 类型 CUSTOMER-客户 MERCHANT-商户
	 */
	private String userType;

	/**
	 * 资方id
	 */
	private String funderId;

}