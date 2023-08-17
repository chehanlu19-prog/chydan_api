package com.kuye.chydan.service.core.dto.partner;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Description:
 * User: li.xiang
 * Date:2023/8/17 15:37
 */
@Data
public class PartnerQueryReq {

	/**
	 * 合作方编号
	 */
	@ApiModelProperty(value="合作方编号")
	private String partnerId;

	/**
	 * 授权码
	 */
	@ApiModelProperty(value="授权码")
	private String authCode;
}
