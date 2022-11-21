package com.kuye.chydan.service.order.dto.req;

import com.kuye.chydan.common.core.annotation.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description
 * @date 2022-11-16 17:47
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryMchDisReqDto {

	//商家id
	private String merchantId;

	//用户id
	@NotNull
	private String customerId;
}
