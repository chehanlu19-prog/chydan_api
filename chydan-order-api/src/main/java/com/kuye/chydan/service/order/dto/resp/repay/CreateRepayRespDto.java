package com.kuye.chydan.service.order.dto.resp.repay;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 创建尾单
 * @author chydan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateRepayRespDto {

	private String repayOrderId;
	private String repayAmt;

}
