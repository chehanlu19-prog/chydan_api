package com.kuye.chydan.service.core.dto.card;

import com.kuye.chydan.common.core.util.ParamValidateUtils;
import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import lombok.Data;

import java.util.List;

/**
 * Description:
 * User: li.xiang
 * Date:2023/5/8 10:10
 */
@Data
public class OrganCardBatchQueryReqDto implements ApiReqContentDto {

	@NotNull
	private List<OrganCardBatchDto> organList;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
