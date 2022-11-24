package com.kuye.chydan.service.order.dto.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 查询资方看板信息
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FunderDashboardInfoReq {

	@ApiModelProperty("查询日期")
	private String queryDate;

	@ApiModelProperty("资方编号")
	private String funderId;

	@ApiModelProperty("商户编号")
	private String testMerchant;

	public static FunderDashboardInfoReq build(String queryDate,String funderId,String testMerchant) {
		return new FunderDashboardInfoReq(queryDate,funderId,testMerchant);
	}

}
