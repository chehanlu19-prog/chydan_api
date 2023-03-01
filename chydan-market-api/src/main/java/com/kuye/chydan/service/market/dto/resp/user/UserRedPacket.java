package com.kuye.chydan.service.market.dto.resp.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author taoye
 * @description
 * @date 2023-02-22 16:08
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRedPacket {


	/**
	 * 日期
	 */
	private String consumeDate;
	/**
	 * amount
	 */

	private String amount;

	private List<UserRedPacketDetails> details;
}
