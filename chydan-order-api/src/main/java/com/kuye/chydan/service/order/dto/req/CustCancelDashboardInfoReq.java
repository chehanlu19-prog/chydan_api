package com.kuye.chydan.service.order.dto.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @description: 查询用户清账订单数
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustCancelDashboardInfoReq {

	@ApiModelProperty("查询日期")
	private String queryDate;

	@ApiModelProperty("客户编号")
	private List<String> customerId;

	@ApiModelProperty("商户编号")
	private String testMerchant;

	public static CustCancelDashboardInfoReq build(String queryDate, List<String> customerIds, String testMerchant) {
		return new CustCancelDashboardInfoReq(queryDate,customerIds,testMerchant);
	}

}
