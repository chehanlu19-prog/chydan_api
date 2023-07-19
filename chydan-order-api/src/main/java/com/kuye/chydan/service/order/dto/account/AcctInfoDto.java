package com.kuye.chydan.service.order.dto.account;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @version 1.0
 * @desc 余额查询
 * @date 2022/7/27 11:18
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "余额查询")
public class AcctInfoDto {

	/**
	 * 账户信息
	 */
	@ApiModelProperty(value = "账户信息")
	private String acctId;

	/**
	 * 余额
	 */
	@ApiModelProperty(value = "余额")
	private String totalAmt;

	/**
	 * 放款余额
	 */
	@ApiModelProperty(value = "放款余额")
	private String loanAmt;

	/**
	 * 服务费余额
	 */
	@ApiModelProperty(value = "服务费余额")
	private String feeAmt;

	/**
	 * 在途余额
	 */
//	@ApiModelProperty(value = "在途余额")
//	private String pendAmt;

	/**
	 * 账户状态
	 * "00-正常
	 * 01-冻结
	 * 02-止付
	 * 04-申请中
	 * 05-注销"
	 */
	@ApiModelProperty(value = "账户状态")
	private String status;

	/**
	 * 账户创建时间
	 * yyyy-MM-dd HH:mm:ss
	 */
	@ApiModelProperty(value = "账户创建时间")
	private String createdTime;

	/**
	 * 支付通道编号
	 */
	@ApiModelProperty(value = "支付通道编号")
	private String galleryId;

	/**
	 * 支付通道名称
	 */
	@ApiModelProperty(value = "支付通道名称")
	private String galleryName;

	/**
	 * 币种
	 */
	@ApiModelProperty(value = "币种")
	private String currency;

}
