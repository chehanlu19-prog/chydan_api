package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @description:归属地信息
 * @author: ali.lv
 * @create: 2023/02/15 10:59
 **/
@Data
@ApiModel(value = "归属地信息")
public class ProvinceResp {

	/**
	 * 省份
	 */
	@ApiModelProperty(value="省份")
	private String province;

	/**
	 * 城市
	 */
	@ApiModelProperty(value="城市")
	private String city;
}
