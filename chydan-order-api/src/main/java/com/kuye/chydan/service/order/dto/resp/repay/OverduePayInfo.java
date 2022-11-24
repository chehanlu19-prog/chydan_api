package com.kuye.chydan.service.order.dto.resp.repay;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/25 15:17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OverduePayInfo {

	private int seqno;
	private String payOrderId;
	private String planPayDate;
	private String planPayAmt;
	private String overdueDays;
	private String overduePayAmt;
	private String repayStatus;
	private String refundAmt;
	private String refundDiscountAmt;
	private String paidAmt;
}
