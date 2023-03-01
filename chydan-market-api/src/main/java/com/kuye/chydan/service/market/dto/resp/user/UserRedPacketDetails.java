package com.kuye.chydan.service.market.dto.resp.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description
 * @date 2023-02-22 16:09
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRedPacketDetails {

	/**
	 * 领取时间
	 */
	private String receiveTime;


	/**
	 * 领取金额
	 */
	private String discountAmt;
}
