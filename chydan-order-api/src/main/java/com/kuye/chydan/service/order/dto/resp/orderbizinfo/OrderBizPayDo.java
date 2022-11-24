package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/15 17:36
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderBizPayDo {

	/**
	 * 订单子编号
	 */
	@ApiModelProperty(value = "订单子编号")
	private String subOrderId;

	/**
	 * 商户订单号
	 */
	@ApiModelProperty(value = "商户订单号")
	private String orderId;

	/**
	 * 序号:0,1,2,3
	 */
	@ApiModelProperty(value = "序号:0,1,2,3")
	private Integer seqno;

	/**
	 * 还款单号
	 */
	@ApiModelProperty(value = "还款单号")
	private String repayOrderId;

	/**
	 * 支付方式编号
	 */
	@ApiModelProperty(value = "支付方式编号")
	private String payMethId;

	/**
	 * 计划还款日期
	 */
	@ApiModelProperty(value = "计划还款日期")
	private LocalDateTime planRepayDate;

	/**
	 * 计划还款金额
	 */
	@ApiModelProperty(value = "计划还款金额")
	private BigDecimal planRepayAmt;

	/**
	 * 还款提醒开始时间
	 */
	@ApiModelProperty(value = "还款提醒开始时间")
	private LocalDateTime repayRemindStartTime;

	/**
	 * 实际还款日期
	 */
	@ApiModelProperty(value = "实际还款日期")
	private LocalDateTime actualRepayDate;

	/**
	 * 实际还款金额
	 */
	@ApiModelProperty(value = "实际还款金额")
	private BigDecimal actualRepayAmt;

	/**
	 * 订单营销金额
	 */
	@ApiModelProperty(value = "订单营销金额")
	private BigDecimal orderDiscountAmt;

	/**
	 * 订单状态:00-待还款，10-逾期待还款，20-还款中，01-已还款，21-提前还款，11-逾期已还款，30-退款中，31-退款成功
	 */
	@ApiModelProperty(value = "订单状态:00-待还款，10-逾期待还款，20-还款中，01-已还款，21-提前还款，11-逾期已还款，30-退款中，31-退款成功")
	private String orderStatus;

	/**
	 * 订单状态备注
	 */
	@ApiModelProperty(value = "订单状态备注")
	private String orderStatusDesc;

	/**
	 * 订单支付时间
	 */
	@ApiModelProperty(value = "订单支付时间")
	private LocalDateTime orderPayTime;

	/**
	 * 支付流水号
	 */
	@ApiModelProperty(value = "支付流水号")
	private String payNo;

	/**
	 * 收款人
	 */
	private String payerId;

	/**
	 * 付款人
	 */
	private String payeeId;

	/**
	 * 逾期天数
	 */
	@ApiModelProperty(value = "逾期天数")
	private Integer overdueDay;

	/**
	 * 逾期金额
	 */
	@ApiModelProperty(value = "逾期金额")
	private BigDecimal overdueAmt;

	/**
	 * 退款ID
	 */
	@ApiModelProperty(value = "退款ID")
	private String refundId;

	/**
	 * 已退金额
	 */
	@ApiModelProperty(value = "已退金额")
	private BigDecimal refundAmt;

	/**
	 * 已退营销金额
	 */
	@ApiModelProperty(value = "已退营销金额")
	private BigDecimal refundDiscountAmt;

	/**
	 * 退款完成时间
	 */
	@ApiModelProperty(value = "退款完成时间")
	private LocalDateTime refundCompTime;

	/**
	 * 撤销放款(收买撤销)  00:放款成功 01:撤销放款
	 */
	@ApiModelProperty(value = "撤销放款(收买撤销)  00:放款成功 01:撤销放款")
	private String depositLoanStatus;

	/**
	 * templateType
	 */
	@ApiModelProperty(value = "templateType")
	private String templateType;

	/**
	 * 创建时间
	 */
	@ApiModelProperty(value = "创建时间")
	private LocalDateTime createdTime;

	/**
	 * 修改时间
	 */
	@ApiModelProperty(value = "修改时间")
	private LocalDateTime updatedTime;

	/**
	 * 扩展
	 */
	@ApiModelProperty(value = "扩展")
	private Object extInfo;

	public OrderBizPayDo(String subOrderId, int seqno, BigDecimal currentAmt, LocalDateTime repayDate) {
		this.subOrderId = subOrderId;
		this.seqno = seqno;
		this.planRepayAmt = currentAmt;
		this.planRepayDate = repayDate;
	}

	public static OrderBizPayDo build(String subOrderId, int seqno, BigDecimal currentAmt, LocalDateTime repayDate) {
		return new OrderBizPayDo(subOrderId, seqno, currentAmt, repayDate);
	}

}
