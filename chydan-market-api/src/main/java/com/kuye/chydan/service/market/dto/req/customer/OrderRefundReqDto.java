package com.kuye.chydan.service.market.dto.req.customer;

import com.kuye.chydan.common.core.util.ParamValidateUtils;
import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2023/02/21 17:32:27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRefundReqDto implements ApiReqContentDto {

	@NotNull
	private String bizOrderId;

	@NotNull
	private List<String> type;
	
	@NotNull
	private BigDecimal amount;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
