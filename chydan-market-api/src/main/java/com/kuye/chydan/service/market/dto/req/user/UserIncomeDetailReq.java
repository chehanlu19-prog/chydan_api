package com.kuye.chydan.service.market.dto.req.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description 根据日期查看收益明细
 * @date 2023-03-02 11:11
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserIncomeDetailReq {

	private String consumeDate;

	private String type;

}
