package com.kuye.chydan.service.market.dto.req.settle;

import lombok.Data;

import java.util.List;

/**
 * Description: 结算结果通知入参
 * User: li.xiang
 * Date:2023/2/23 10:04
 */
@Data
public class SettlePayResultReqDto {

	/**
	 * 响应数据
	 */
	private List<BalancesBackDto> balances;
	/**
	 * 响应吗
	 */
	private String code;
	/**
	 * 响应描述
	 */
	private String msg;
	/**
	 * 请求流水号
	 */
	private String request_id;
	/**
	 * 密钥
	 */
	private String appkey;
}
