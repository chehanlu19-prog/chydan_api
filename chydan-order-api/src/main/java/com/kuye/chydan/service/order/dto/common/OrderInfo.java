package com.kuye.chydan.service.order.dto.common;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 14:42
 */
@Data
public class OrderInfo {

	@ApiModelProperty("订单号")
	private String orderId;

	@ApiModelProperty("外部订单号")
	private String outOrderId;

	@ApiModelProperty("订单状态")
	private String orderStatus;

	@ApiModelProperty("订单类型")
	private String orderType;

	@ApiModelProperty("订单来源")
	private String orderSource;

	@ApiModelProperty("产品码 线上支付,线下扫码")
	private String productCode;

	@ApiModelProperty("回调地址")
	private String returnUrl;

	@ApiModelProperty("中断地址 用户取消支付跳转的页面")
	private String quitUrl;

	@ApiModelProperty("通知地址")
	private String notifyUrl;

	@ApiModelProperty("订单标题")
	private String subject;

	@ApiModelProperty("订单总金额")
	private String orderAmt;

	@ApiModelProperty("优惠金额")
	private BigDecimal discountAmt;

	@ApiModelProperty("用户已付金额")
	private BigDecimal paidAmt;

	@ApiModelProperty("用户应付金额")
	private BigDecimal payableAmt;

	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@ApiModelProperty("创建时间")
	private LocalDateTime createTime;

	@ApiModelProperty("支付完成时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime paidTime;

}
