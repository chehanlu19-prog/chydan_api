package com.kuye.chydan.service.market.dto.req.customer;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2023/02/21 17:30:00
 */
@Data
public class GetBestRedPacketReqDto implements ApiReqContentDto {

	@NotNull
	private String customerId;
	@NotNull
	@ApiModelProperty("订单ID")
	private String orderId;
	@NotNull
	@ApiModelProperty("订单金额")
	private String orderAmt;
	@NotNull
	@ApiModelProperty("商户ID")
	private String merchantId;
	private String storeId;
	private List<String> goodsIds;
	private String phoneNumber;

	private String repayOrderId;

	private String lockId;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}

}
