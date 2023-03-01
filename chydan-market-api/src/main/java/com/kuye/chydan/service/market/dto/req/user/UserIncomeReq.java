package com.kuye.chydan.service.market.dto.req.user;

import com.kuye.chydan.common.core.annotation.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description
 * @date 2023-02-22 14:15
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserIncomeReq   {

	/**
	 * 参考 CustUsedType
	 * UN_USED-未使用
	 * "USED", "已使用"
	 * "USELESS", "作废"
	 */
	@NotNull
	private String type;


}
