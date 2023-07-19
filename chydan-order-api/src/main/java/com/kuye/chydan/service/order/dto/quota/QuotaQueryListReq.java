package com.kuye.chydan.service.order.dto.quota;

import lombok.Data;

import java.util.List;

/**
 * @author ：hwx
 * @date ：Created in 2022/8/16 16:10
 * @description：
 * @modified By：
 * @version:
 */
@Data
public class QuotaQueryListReq {

	/**
	 * 额度类型：00 - 平台额度  10 - 专用额度
	 */
	private String quotaType;

	/**
	 * 客户ID
	 */
	private List<String> userIds;

	/**
	 * 类型 CUSTOMER-客户 MERCHANT-商户
	 */
	private String userType;
}