package com.kuye.chydan.service.order.dto.req.account;

import com.kuye.chydan.common.core.dto.Page;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
public class AcctBooksDto {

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
	 * 余额
	 */
	@ApiModelProperty(value = "机构id")
	private List<String>  organIds;

	/**
	 * 余额
	 */
	@ApiModelProperty(value = "机构名称")
	private String userName;

	private Page page;

}
