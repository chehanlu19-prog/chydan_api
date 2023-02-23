package com.kuye.chydan.service.market.dto.req.customer;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @version 1.0
 * @Description 核销/退款入参
 * @Author lvzhen
 * @Date 2023/02/23 10:23:23
 */
@Data
public class WriteOffReqDto {


	@ApiModelProperty("订单编号")
	private String orderId;

	@ApiModelProperty("客户id")
	private String customerId;


	private String type;
}