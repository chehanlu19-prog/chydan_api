package com.kuye.chydan.service.order.dto.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 根据客户待还款订单查询商户信息
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QueryCustWaitRepayMchInfoReq{

	@ApiModelProperty("用户编号")
	private String userId;

	public static QueryCustWaitRepayMchInfoReq build(String userId) {
		return new QueryCustWaitRepayMchInfoReq(userId);
	}

}
