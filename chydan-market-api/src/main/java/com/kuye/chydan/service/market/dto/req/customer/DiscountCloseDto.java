package com.kuye.chydan.service.market.dto.req.customer;

import com.kuye.chydan.common.core.annotation.NotNull;
import lombok.Data;

/**
 * Description:营销关闭dto
 * User: li.xiang
 * Date:2023/7/24 14:03
 */
@Data
public class DiscountCloseDto {

	@NotNull
	private String bizOrderId;

	@NotNull
	private String customerId;

	@NotNull
	private String discountType;

}
