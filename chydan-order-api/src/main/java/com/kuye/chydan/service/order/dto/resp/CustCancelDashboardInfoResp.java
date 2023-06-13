package com.kuye.chydan.service.order.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @description: 查询用户取消支付交易数
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustCancelDashboardInfoResp {

	private String customerId;

	private BigDecimal creditQuota;

	@ApiModelProperty("当日取消支付订单数")
	private int payCancelCnt;

	@ApiModelProperty("当日取消支付订单金额")
	private BigDecimal payCancelAmt;
}
