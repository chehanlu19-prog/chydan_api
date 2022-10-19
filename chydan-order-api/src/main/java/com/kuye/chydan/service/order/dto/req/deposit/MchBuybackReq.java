package com.kuye.chydan.service.order.dto.req.deposit;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 查询商户新增逾期回购信息
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MchBuybackReq {

	@ApiModelProperty("查询日期")
	private String queryDate;

	@ApiModelProperty("商户编号")
	private String merchantId;

	public static MchBuybackReq build(String queryDate,String merchantId) {
		return new MchBuybackReq(queryDate,merchantId);
	}

}
