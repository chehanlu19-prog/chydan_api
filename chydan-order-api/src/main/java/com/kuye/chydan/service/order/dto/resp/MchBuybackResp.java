package com.kuye.chydan.service.order.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @description: 查询商户新增逾期回购信息
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MchBuybackResp {

	@ApiModelProperty("回购金额")
	private BigDecimal buybackAmt;

	@ApiModelProperty("回购回款金额")
	private BigDecimal buybackReturnAmt;

}
