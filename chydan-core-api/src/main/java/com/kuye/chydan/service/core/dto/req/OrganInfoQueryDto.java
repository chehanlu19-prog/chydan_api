package com.kuye.chydan.service.core.dto.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author jiy.fang
 * @description
 * @date 2021/12/6 10:39
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "机构名称查询")
public class OrganInfoQueryDto {

	/**
	 * 机构类型
	 */

	private String type;

	private String organId;

	private String partnerId;

	public static OrganInfoQueryDto build(String type, String organId, String partnerId) {
		return new OrganInfoQueryDto(type, organId, partnerId);
	}
}
