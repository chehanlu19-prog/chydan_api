package com.kuye.chydan.service.market.dto.resp.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description 打款明细
 * @date 2023-02-22 17:39
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSettleResp {

	/**
	 * 交易日期
	 */
	private String  transDate;

	/**
	 * 打款金额
	 */
	private String  settleAmt;

	/**
	 * 打款日期
	 */
	private String  settleDate;

}
