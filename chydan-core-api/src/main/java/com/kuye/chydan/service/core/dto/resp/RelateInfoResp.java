package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @description:关联信息
 * @author: ali.lv
 * @create: 2022/11/17 10:59
 **/
@Data
@ApiModel(value = "关联信息")
public class RelateInfoResp {

	/**
	 * 关联编号
	 */
	@ApiModelProperty(value="关联编号")
	private String id;

	/**
	 * 关联名称
	 */
	@ApiModelProperty(value="关联名称")
	private String name;
}
