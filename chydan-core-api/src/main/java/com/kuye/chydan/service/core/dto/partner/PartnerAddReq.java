package com.kuye.chydan.service.core.dto.partner;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import lombok.Data;

/**
 * Description:新增合作方
 * User: li.xiang
 * Date:2023/8/17 13:40
 */
@Data
public class PartnerAddReq implements ApiReqContentDto {

	/**
	 * 合作方名称
	 */
	@NotNull
	private String partnerName;

	/**
	 * 合作方名称
	 */
	private String partnerId;

	/**
	 * 联系人姓名
	 */
	@NotNull
	private String contactPerson;
	/**
	 * 联系人手机号
	 */
	@NotNull
	private String contactPhone;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
