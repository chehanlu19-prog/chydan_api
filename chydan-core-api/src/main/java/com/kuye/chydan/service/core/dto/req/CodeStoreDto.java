package com.kuye.chydan.service.core.dto.req;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @description: 二维码查询Dto
 * @author: hwx
 * @create: 2022/01/10
 **/
@Data
@ApiModel(value = "二维码查询Dto")
public class CodeStoreDto implements ApiReqContentDto, Serializable {
	@ApiModelProperty(value = "二维码编号")
	@NotNull
	private String codeId;


	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
