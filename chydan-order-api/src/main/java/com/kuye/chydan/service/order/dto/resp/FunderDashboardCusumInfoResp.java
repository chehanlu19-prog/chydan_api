package com.kuye.chydan.service.order.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @description: 查询资方累计数据看板信息
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FunderDashboardCusumInfoResp {

	@ApiModelProperty("逾期总金额(不含还款)")
	private BigDecimal overdueTotalAmt;

	@ApiModelProperty("在贷余额")
	private BigDecimal onLoanAmt;

	@ApiModelProperty("回购总金额(不含还款)")
	private BigDecimal buybackTotalAmt;
}
