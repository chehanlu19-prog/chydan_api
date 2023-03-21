package com.kuye.chydan.service.market.dto.resp.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author taoye
 * @description 红包明细
 * @date 2023-02-22 16:00
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserIncomeResp {

	/**
	 * 已赚取总金额
	 */
	private String earnAmount;

	/**
	 * 失效总笔数
	 */
	private String expireTotal;

	/**
	 * 在路上总笔数
	 */
	private String receiveTotal;

	/**
	 *已使用总笔数
	 *
	 *
	 */
	private String consumeTotal;


	/**
	 *
	 红包列表
	 */
	private List<UserRedPacket> list;





}
