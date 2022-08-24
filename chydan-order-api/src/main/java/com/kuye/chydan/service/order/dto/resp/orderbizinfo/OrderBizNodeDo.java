package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/15 17:49
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderBizNodeDo {
	/**
	 * 业务订单ID:商户订单号、退款订单号、还款订单号
	 */
	@ApiModelProperty(value = "业务订单ID:商户订单号、退款订单号、还款订单号")
	private String bizOrderId;

	/**
	 * 子支付订单号
	 */
	@ApiModelProperty(value = "子支付订单号")
	private String subOrderId;

	/**
	 * 业务类型：00 - 全额付,10 - 首款支付,20 - 单笔尾款支付,21 - 单笔逾期支付,22 - 合并逾期支付,23 - 合并还款,30 - 全额退款,31 - 部分退款
	 */
	@ApiModelProperty(value = "业务类型：00 - 全额付,10 - 首款支付,20 - 单笔尾款支付,21 - 单笔逾期支付,22 - 合并逾期支付,23 - 合并还款,30 - 全额退款,31 - 部分退款")
	private String bizType;

	/**
	 * 业务节点:00 - 支用检查,01 - 额度圈存,02 - 借款申请,10 - 用户付款,11 - 用户还款,12 - 营销处理,13 - 资方放款,14 - 资方分润,15 - 服务费收取,16- 手续费收取,20  - 放款通知,21 - 还款通知,22 - 借款申请取消,23 - 商户退款通知,30 - 订单关闭,31 - 额度解圈存
	 */
	@ApiModelProperty(value = "业务节点:00 - 支用检查,01 - 额度圈存,02 - 借款申请,10 - 用户付款,11 - 用户还款,12 - 营销处理,13 - 资方放款,14 - 资方分润,15 - 服务费收取,16- 手续费收取,20  - 放款通知,21 - 还款通知,22 - 借款申请取消,23 - 商户退款通知,30 - 订单关闭,31 - 额度解圈存")
	private String bizNode;

	/**
	 * 状态:00-处理中，01-处理成功，09-处理失败 02- 已取消
	 */
	@ApiModelProperty(value = "状态:00-处理中，01-处理成功，09-处理失败 02- 已取消")
	private String status;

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
}
