package com.kuye.chydan.service.market.dto.req.settle;

import lombok.Data;

import java.util.List;

/**
 * Description:
 * User: li.xiang
 * Date:2023/2/23 10:04
 */
@Data
public class SettlePayResultReqDto {

	private List<BalancesBackDto> balances;
}
