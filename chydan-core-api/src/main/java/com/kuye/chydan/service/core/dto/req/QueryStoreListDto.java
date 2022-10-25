package com.kuye.chydan.service.core.dto.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description 根据商户id查询门店信息
 * @date 2022-10-25 10:01
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryStoreListDto {

	/**
	 * 商户id
	 */
	private String merchantId;
}
