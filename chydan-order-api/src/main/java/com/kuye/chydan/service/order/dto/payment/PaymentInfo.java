package com.kuye.chydan.service.order.dto.payment;

import com.kuye.chydan.service.order.dto.common.DeviceInfo;
import com.kuye.chydan.service.order.dto.common.RequesterInfo;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 支付信息
 * @author hanlu.che
 * @date 2022/8/17 10:53
 */

@Data
public class PaymentInfo {
	/**
	 * 请求方信息
	 */
	private RequesterInfo requesterInfo;

	/**
	 * 设备信息
	 */
	private DeviceInfo deviceInfo;

	/**
	 * 订单号
	 */
	private String  orderId;

	/**
	 * 客户ID
	 */
	private String customerId;

	/**
	 * 支付金额
	 */
	private BigDecimal payAmount;

	/**
	 * appid
	 */
	private String openId;

	/**
	 * 支付来源
	 */
	private String terminal;

	/**
	 * 支付方式  后期由前端送
	 */
	private String payType;

}
