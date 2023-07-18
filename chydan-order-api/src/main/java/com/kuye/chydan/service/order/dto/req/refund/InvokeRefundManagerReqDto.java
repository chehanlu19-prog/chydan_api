package com.kuye.chydan.service.order.dto.req.refund;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description:订单退款申请请求业务参数(管理端)
 * User: li.xiang
 * Date:2022/8/29 14:23
 */
@Data
@ApiModel(value = "订单退款申请请求业务参数")
public class InvokeRefundManagerReqDto {

	/**
	 * 操作者编号
	 */
	@ApiModelProperty(value="操作者编号")
	private String operatorId;

	/**
	 * 操作者名称
	 */
	@ApiModelProperty(value="操作者名称")
	private String operatorName;

	/**
	 * 原支付订单号
	 */
	@ApiModelProperty(value="原支付订单号")
	private String orderId;

	/**
	 * 原外部支付订单号
	 */
	@ApiModelProperty(value="原外部支付订单号")
	private String outOrderId;

	/**
	 * 退款金额
	 */
	@ApiModelProperty(value="退款金额")
	private String refundAmt;

	/**
	 * 退款原因
	 */
	@ApiModelProperty(value="退款原因")
	private String reason;

	/**
	 * 请求时间
	 */
	private LocalDateTime reqTime;

	/**
	 * 商户号
	 */
	@ApiModelProperty(value="商户号")
	private String merchantId;

}
