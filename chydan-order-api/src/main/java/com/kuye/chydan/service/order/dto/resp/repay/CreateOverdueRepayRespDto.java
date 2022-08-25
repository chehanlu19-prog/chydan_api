package com.kuye.chydan.service.order.dto.resp.repay;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 创建逾期尾单
 *
 * @author chydan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOverdueRepayRespDto {

	private String customerId;
	private String repayOrderId;
	private BigDecimal repaySumAmt;
	private BigDecimal overdueSumAmt;
	private int subOrderSize;
	private List<OverdueOrderInfo> orderInfoList;


}
