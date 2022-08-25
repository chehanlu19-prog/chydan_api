package com.kuye.chydan.service.order.dto.req.repay;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 创建尾单
 *
 * @author chydan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateRepayReq {

	private String sourceType;
	private String sourceId;
	private String bizChannel;
	private String customerId;
	private String payOrderId;
	private String overTime;


}
