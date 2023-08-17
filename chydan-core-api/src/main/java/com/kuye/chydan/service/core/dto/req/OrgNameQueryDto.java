package com.kuye.chydan.service.core.dto.req;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author jiy.fang
 * @description
 * @date 2021/12/6 10:39
 */

@Data
@ApiModel(value = "机构名称查询")
public class OrgNameQueryDto implements ApiReqContentDto {

	@ApiModelProperty(value = "机构号", required = true)
	@NotNull
	private String organId;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
