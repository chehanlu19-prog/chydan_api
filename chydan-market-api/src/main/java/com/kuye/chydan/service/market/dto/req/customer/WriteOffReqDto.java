package com.kuye.chydan.service.market.dto.req.customer;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @version 1.0
 * @Description 核销/退款入参
 * @Author lvzhen
 * @Date 2023/02/23 10:23:23
 */
@Data
public class WriteOffReqDto implements ApiReqContentDto {

	@NotNull
	@ApiModelProperty("订单编号")
	private String orderId;

	@ApiModelProperty("客户id")
	private String customerId;

	@NotNull
	private String type;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}