package com.kuye.chydan.service.core.dto.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Description:验签接口请求参数
 * User: li.xiang
 * Date:2023/1/4 14:19
 */
@Data
@ApiModel(value = "验签接口请求参数")
public class ValidateSignReqDto {

	/**
	 * 调用方，不送默认: ALL
	 * ALL 不限
	 * MESSAGE 消息中心
	 */
	@ApiModelProperty(value = "调用方:ALL 不限 MESSAGE 消息中心,不送默认: ALL")
	private String caller;
	/**
	 * 机构号
	 */
	@ApiModelProperty(value = "机构号")
	private String organId;
	/**
	 * 验签内容
	 */
	@ApiModelProperty(value = "验签内容")
	private String content;

}
