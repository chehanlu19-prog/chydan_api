package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModelProperty;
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
public class OrderLinkCustomerReq {

	@ApiModelProperty("内部订单号")
	private String orderId;

	@ApiModelProperty("用户号")
	private String customerId;

	private String customerName;

	private String phoneNumber;
}
