package com.kuye.chydan.service.order.dto.req.account;

import com.kuye.chydan.common.core.dto.Page;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class PartnerAcctQueryDto {

	/**
	 * 账户信息
	 */
	@ApiModelProperty(value = "账户信息")
	private List<String> userIds;

	/**
	 * 余额
	 */
	@ApiModelProperty(value = "账簿类型")
	private String bookType;

	/**
	 * 机构id
	 */
	@ApiModelProperty(value = "机构id")
	private String organId;

	/**
	 * 余额
	 */
	@ApiModelProperty(value = "机构名称")
	private String organName;

}
