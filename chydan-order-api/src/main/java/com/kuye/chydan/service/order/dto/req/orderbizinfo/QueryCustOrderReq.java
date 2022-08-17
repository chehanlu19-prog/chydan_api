package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @version 1.0
 * @desc 用户订单列表查询
 * @date 2022/8/16 16:31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QueryCustOrderReq {


	@ApiModelProperty(value = "用户id")
	private String customerId;

	@ApiModelProperty(value = "查询类型")
	private String queryType;


	@ApiModelProperty("商户编号")
	private String merchantId;

	@ApiModelProperty("当前页数")
	private Integer pageNo;

	@ApiModelProperty("页面大小")
	private Integer pageSize;
}
