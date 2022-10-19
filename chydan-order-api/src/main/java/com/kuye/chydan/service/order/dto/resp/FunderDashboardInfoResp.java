package com.kuye.chydan.service.order.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @description: 查询资方看板信息
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FunderDashboardInfoResp {

	@ApiModelProperty("逾期订单数")
	private int overdueCnt;

	@ApiModelProperty("逾期订单人数")
	private int overdueCustCnt;

	@ApiModelProperty("逾期订单金额")
	private BigDecimal overdueAmt;

	@ApiModelProperty("当日回购回款金额")
	private BigDecimal buybackReturnAmt;

	@ApiModelProperty("当日新增回购金额")
	private BigDecimal buybackAmt;

	@ApiModelProperty("逾期退款金额")
	private BigDecimal overdueRefundAmt;

	@ApiModelProperty("在逾期状态订单数")
	private int inOverdueCnt;

	@ApiModelProperty("授信成功用户数")
	private int creditSuccCnt;

	@ApiModelProperty("授信失败用户数")
	private int creditFailCnt;
}
