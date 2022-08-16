package com.kuye.chydan.service.order.dto.common;

import lombok.Builder;
import lombok.Getter;

/**
 * @description:分期付款信息
 * @author: ali.lv
 * @create: 2022/8/16 4:11 下午
 **/
@Getter
@Builder
public class DeferredPayInfo {

	/**
	 * 序号
	 */
	private int amount;

	/**
	 * 状态
	 */
	private String status;

	/**
	 * 支付方式
	 */
	private String payType;

	/**
	 * 支付时间
	 */
	private String payTime;

	/**
	 * 计划付款时间
	 */
	private String planPayDate;

	/**
	 * 支付金额
	 */
	private String payAmt;

	/**
	 * 计划付款金额
	 */
	private String planPayAmt;

	/**
	 * 已退金额
	 */
	private String refundAmt;

	/**
	 * 优惠金额
	 */
	private String discountAmt;

	/**
	 * 已退营销金额
	 */
	private String refundDiscountAmt;

	/**
	 * 逾期支付金额
	 */
	private String overduePayAmt;

	/**
	 * 逾期天数
	 */
	private String overdueDays;

	/**
	 * 支付单号
	 */
	private String payOrderId;

	/**
	 * 买断标识
	 */
	private String buyoutFlag;
}
