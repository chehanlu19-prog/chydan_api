package com.kuye.chydan.service.market.dto.req.customer;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2023/02/21 17:30:00
 */
@Data
public class QueryRedPacketReqDto {

	private String customerId;
	@ApiModelProperty("订单ID")
	private String orderId;
	@ApiModelProperty("订单金额")
	private String orderAmt;
	@ApiModelProperty("用户ID")
	private Long userId;
	@ApiModelProperty("商户ID")
	private String merchantId;
	private String status;


}
