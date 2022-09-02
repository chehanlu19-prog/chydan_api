package com.kuye.chydan.service.core.dto.account;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc 资方绑定银行账户查询
 * @date 2022/7/28 10:07
 */
@Data
@ApiModel
public class BankAcctRespDto {

	/**
	 * 收款银行账户ID
	 */
	@ApiModelProperty(value = "收款银行账户ID")
	private String bankAcctId;

	/**
	 * 银行账户名称
	 */
	@ApiModelProperty(value = "银行账户名称")
	private String bankAcctName;

	/**
	 * 银行编号
	 */
	@ApiModelProperty(value = "银行编号")
	private String bankId;
}
