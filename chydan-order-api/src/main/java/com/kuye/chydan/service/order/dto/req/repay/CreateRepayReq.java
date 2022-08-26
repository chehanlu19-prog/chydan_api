package com.kuye.chydan.service.order.dto.req.repay;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 创建尾单
 *
 * @author lvzhen
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateRepayReq {

	private String sourceType;
	private String sourceId;
	private String orderSource;
	private String customerId;
	private String payOrderId;
	private String overTime;


}
