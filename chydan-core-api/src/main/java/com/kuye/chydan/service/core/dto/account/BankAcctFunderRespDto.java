package com.kuye.chydan.service.core.dto.account;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc
 * @date 2022/7/28 10:45
 */
@Data
@ApiModel
public class BankAcctFunderRespDto {

	/**
	 *银行账户号，卡号
	 */
	@ApiModelProperty(value = "银行账户号")
	private String bankAcctNo;

	/**
	 *开户行名称
	 */
	@ApiModelProperty(value = "开户行名称")
	private String bankName;


	/**
	 *
	 */
	@ApiModelProperty(value = "银行编号")
	private String bankId;

	@ApiModelProperty(value="主键")
	private String bindLogId;

}
