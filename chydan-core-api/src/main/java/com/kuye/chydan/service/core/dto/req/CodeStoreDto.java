package com.kuye.chydan.service.core.dto.req;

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
public class CodeStoreDto implements Serializable {
	@ApiModelProperty(value = "二维码编号")
	private String codeId;

}
