package com.kuye.chydan.service.market.dto.req.customer;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import lombok.Data;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2022/11/15 18:23:36
 */
@Data
public class ReceiveRedPacketReqDto implements ApiReqContentDto {

	@NotNull
	private String redPacketCode;

	@NotNull
	private String customerId;

	private String customerName;

	private String customerPhone;


	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
