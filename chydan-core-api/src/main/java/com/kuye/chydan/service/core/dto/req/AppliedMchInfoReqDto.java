package com.kuye.chydan.service.core.dto.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ali.lv
 * @version 1.0
 * @desc 查询已签约商户信息
 * @date 2022/7/28 14:03
 */
@Data
@ApiModel
@AllArgsConstructor
@NoArgsConstructor
public class AppliedMchInfoReqDto {

	/**
	 * 查询日期
	 */
	@ApiModelProperty(value="查询日期")
	private String queryDate;

	/**
	 * 商户名称
	 */
	@ApiModelProperty(value="用户类型")
	private String userType;

	public static AppliedMchInfoReqDto build(String queryDate,String userType){
		return new AppliedMchInfoReqDto(queryDate,userType);
	}

}
