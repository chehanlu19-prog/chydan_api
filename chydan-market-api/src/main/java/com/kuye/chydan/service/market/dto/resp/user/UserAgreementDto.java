package com.kuye.chydan.service.market.dto.resp.user;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description
 * @date 2023-02-21 15:24
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAgreementDto {

	/**
	 * 主键
	 */
	@ApiModelProperty(value="主键")
	private Long id;

	/**
	 * 协议名称
	 */
	@ApiModelProperty(value="协议名称")
	private String agreementName;

	/**
	 * 协议版本号
	 */
	@ApiModelProperty(value="协议版本号")
	private String version;

	/**
	 * 内容
	 */
	@ApiModelProperty(value="内容")
	private String content;

}
