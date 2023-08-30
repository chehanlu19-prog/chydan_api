package com.kuye.chydan.service.order.dto.resp.calc;

import lombok.Data;

/**
 * Description:
 * User: li.xiang
 * Date:2023/6/19 17:59
 */
@Data
public class CalcuFeeRespDto {

	/**
	 * 计费类型
	 */
	private String caleType;

	/**
	 * 计费金额
	 */
	private String feeAmt;
}
