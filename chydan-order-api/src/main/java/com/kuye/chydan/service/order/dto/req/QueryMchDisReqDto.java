package com.kuye.chydan.service.order.dto.req;

import com.kuye.chydan.common.core.annotation.NotNull;
import lombok.Data;

/**
 * @author taoye
 * @description
 * @date 2022-11-16 17:47
 */
@Data
public class QueryMchDisReqDto {

	//商家id
	private String merchantId;

	//用户id
	@NotNull
	private String customerId;
}
