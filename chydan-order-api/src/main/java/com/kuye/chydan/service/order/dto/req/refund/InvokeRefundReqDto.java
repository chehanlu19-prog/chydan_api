package com.kuye.chydan.service.order.dto.req.refund;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description:订单退款申请请求业务参数
 * User: li.xiang
 * Date:2022/8/29 14:23
 */
@Data
public class InvokeRefundReqDto{

	/**
	 * 操作者编号
	 */
	private String operatorId;

	/**
	 * 操作者名称
	 */
	private String operatorName;

	/**
	 * 原支付订单号
	 */
	private String orderId;

	/**
	 * 原外部支付订单号
	 */
	private String outOrderId;

	/**
	 * 外部退款订单号
	 */
	private String outRefundOrderId;

	/**
	 * 退款金额
	 */
	private String refundAmt;

	/**
	 * 通知地址
	 */
	private String notifyUrl;

	/**
	 * 退款原因
	 */
	private String reason;

	/**
	 * 请求时间
	 */
	private LocalDateTime reqTime;

	/**
	 * 退款来源
	 */
	private String source;

	/**
	 * 商户号
	 */
	@ApiModelProperty(value="商户号")
	private String merchantId;

}
