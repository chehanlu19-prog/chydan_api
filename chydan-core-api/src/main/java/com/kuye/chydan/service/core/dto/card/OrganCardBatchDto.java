package com.kuye.chydan.service.core.dto.card;

import com.kuye.chydan.common.core.util.ParamValidateUtils;
import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import lombok.Data;

/**
 * Description:
 * User: li.xiang
 * Date:2023/5/8 14:29
 */
@Data
public class OrganCardBatchDto implements ApiReqContentDto {

	@NotNull
	private String organId;

	private String storeId;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
