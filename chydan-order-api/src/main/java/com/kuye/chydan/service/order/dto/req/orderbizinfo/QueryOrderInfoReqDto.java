package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 13:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QueryOrderInfoReqDto {

	private String orderId;
	private String outOrderId;

}
