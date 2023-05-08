package com.kuye.chydan.service.core.dto.card;

import com.kuye.chydan.api.common.exception.ParamValidateMissException;
import com.kuye.chydan.api.common.util.ParamValidateUtils;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.StringUtils;
import lombok.Data;

/**
 * Description:
 * User: li.xiang
 * Date:2023/5/8 10:10
 */
@Data
public class OrganCardQueryReqDto implements ApiReqContentDto {

	private String organId;

	private String storeId;

	private String cardId;

	private String contentLibraryId;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
		if(StringUtils.isEmpty(this.organId) && StringUtils.isEmpty(this.storeId)
				&& StringUtils.isEmpty(this.cardId) && StringUtils.isEmpty(this.contentLibraryId)){
			throw new ParamValidateMissException("ALL_IS_NULL","请求参数不能全部为空！");
		}
		if(StringUtils.isNotEmpty(this.storeId) && StringUtils.isEmpty(this.organId)){
			throw new ParamValidateMissException("ORGAN_IS_NULL","门店编号对应的机构编号为空！");
		}
	}
}
