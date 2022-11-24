package com.kuye.chydan.service.order.dto.req.deposit;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author taoye
 * @version 1.0
 * @desc 资方保证金变动通知
 * @date 2022/5/5 10:51
 */
@Data
public class DepositNotifyReqDto  {

	/**
	 * 通知类型
	 */
	@ApiModelProperty(value = "通知类型")
	private String noticeType;

	/**
	 * 保证金信息
	 */
	@ApiModelProperty(value = "保证金信息")
	private DepositAmtInfo depositAmtInfo;

	/**
	 * 保证金变动信息
	 */
	@ApiModelProperty(value = "保证金变动信息")
	private DepositAmtChgInfo depositAmtChgInfo;

	/**
	 * 订单号
	 */
	@ApiModelProperty(value = "订单号")
	private String orderId;

	/**
	 * 还款计划列表
	 */
	@ApiModelProperty(value = "还款计划列表")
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


	/**
	 * 保证金变动信息
	 */
	@Data
	public static class DepositAmtChgInfo {

		/**
		 * 可用余额变动金额
		 */
		@ApiModelProperty(value = "可用余额变动金额")
		private String changeUsableAmt;

		/**
		 * 冻结金额变的金额
		 */
		@ApiModelProperty(value = "冻结金额变的金额")
		private String changeFrozenAmt;

		/**
		 * 当前保证金的比例
		 */
		@ApiModelProperty(value = "当前保证金的比例")
		private String depositRatio;
	}

	@Data
	public static class DepositAmtInfo {
		/**
		 * 可用余额
		 */
		@ApiModelProperty(value = "可用余额")
		private String usableAmt;

		/**
		 * 冻结金额
		 */
		@ApiModelProperty(value = "冻结金额")
		private String frozenAmt;
	}
}
