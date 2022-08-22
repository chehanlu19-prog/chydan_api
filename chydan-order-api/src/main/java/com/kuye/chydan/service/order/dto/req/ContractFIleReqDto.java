package com.kuye.chydan.service.order.dto.req;

import com.kuye.chydan.common.core.dto.v2.Validate;
import com.kuye.chydan.common.core.exception.ParamValidateMissException;
import com.kuye.chydan.common.core.util.StringUtils;
import lombok.Data;

import java.io.Serializable;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/3/31 14:32
 */

@Data
public class ContractFIleReqDto implements Serializable, Validate {

	private String orderId;
	private String customerId;

	@Override
	public void validateParam() {
		if (StringUtils.isEmpty(this.orderId)) {
			throw new ParamValidateMissException("","orderId不能为空");
		}
		if (StringUtils.isEmpty(this.customerId)) {
			throw new ParamValidateMissException("","customerId不能为空");
		}
	}
}
