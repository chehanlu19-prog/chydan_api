package com.kuye.chydan.service.order.dto.req.deposit;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author taoye
 * @description 撤销放款通知
 * @date 2022-09-28 17:35
 */
@Data
public class CancelNotifyReqDto {

	/**
	 * 订单号
	 */
	@ApiModelProperty(value = "订单号")
	private String orderId;

	/**
	 * 客户id
	 */
	@ApiModelProperty(value = "客户id")
	private String customerId;


	/**
	 * 需退款给资金方的金额
	 */
	@ApiModelProperty(value = "需退款给资金方的金额")
	private String refundAmt;

	/**
	 * 未还款计划列表
	 */
	@ApiModelProperty(value = "未还款计划列表")
	private List<String> repayPlanList;

	/**
	 * 变动时间
	 */
	@ApiModelProperty(value = "变动时间")
	private String changedTime;

	/**
	 * 通知内容
	 */
	@ApiModelProperty(value = "通知内容")
	private String content;

	/**
	 * 保留字段
	 */
	@ApiModelProperty(value = "保留字段")
	private Object reserved;

	/**
	 * 资方id
	 */
	@ApiModelProperty(value = "资方id")
	private String funderId;

}
