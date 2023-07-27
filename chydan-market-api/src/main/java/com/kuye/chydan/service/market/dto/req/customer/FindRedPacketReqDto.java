package com.kuye.chydan.service.market.dto.req.customer;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2023/02/21 17:32:27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FindRedPacketReqDto implements ApiReqContentDto {

	@NotNull
	private String customerId;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
