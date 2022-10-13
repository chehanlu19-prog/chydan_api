package com.kuye.chydan.service.core.dto.resp;

import com.alibaba.fastjson.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ali.lv
 * @version 1.0
 * @desc 查询已签约商户信息
 * @date 2022/7/28 14:03
 */
@Data
@ApiModel
public class AppliedMchInfoRespDto {

	/**
	 * 商户编号
	 */
	@ApiModelProperty(value="商户编号")
	private String merchantId;

	/**
	 * 商户名称
	 */
	@ApiModelProperty(value="商户名称")
	private String merchantName;

	/**
	 * 商户主体名称
	 */
	@ApiModelProperty(value="商户主体名称")
	private String merchantMainName;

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
