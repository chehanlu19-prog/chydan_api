package com.kuye.chydan.service.order.dto.req.account;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description 提现/充值结果查询req
 * @Author: lvzhen
 * @Date: 2022/7/27 14:14
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryWithdrawRechReqDto implements ApiReqContentDto {

	@ApiModelProperty(value = "外部订单号")
	private String outOrderId;

	@ApiModelProperty(value = "订单号")
	private String orderId;

	@ApiModelProperty(value = "查询类型：WITHDRAW-提现 RECHARGE-充值")
	private String queryType;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
