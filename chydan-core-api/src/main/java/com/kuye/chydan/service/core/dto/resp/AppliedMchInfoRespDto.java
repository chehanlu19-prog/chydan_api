package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ali.lv
 * @version 1.0
 * @desc 查询已签约商户/资方信息
 * @date 2022/7/28 14:03
 */
@Data
@ApiModel
public class AppliedMchInfoRespDto {

	/**
	 * 编号
	 */
	@ApiModelProperty(value="商户编号")
	private String userId;

	/**
	 * 名称
	 */
	@ApiModelProperty(value="商户名称")
	private String userName;

	/**
	 * 主体名称
	 */
	@ApiModelProperty(value="商户主体名称")
	private String userMainName;

	/**
	 * 服务费费率
	 */
	@ApiModelProperty(value="服务费费率")
	private String serviceFee;

	/**
	 * 返佣费率
	 */
	@ApiModelProperty(value="返佣费率")
	private String rakeBackFee;
}
