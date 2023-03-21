package com.kuye.chydan.service.market.dto.resp.customer;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

 /**
  * @Description 
  *   @Author lvzhen
  *   @Date 2023/02/21 17:32:27
  *  @version 1.0
  */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetBestRedPacketRespDto {
	/**
	 * 调整流水编号
	 */
	@ApiModelProperty(value = "调整流水编号")
	private String discountMktId;

	/**
	 * 调整金额
	 */
	@ApiModelProperty(value = "调整金额")
	private String discountAmt;

	/**
	 * 调整活动编号
	 */
	@NotNull
	@ApiModelProperty(value = "调整活动编号")
	private String activityId;

	/**
	 * 出账帐薄号
	 */
	@NotNull
	@ApiModelProperty(value = "出账帐薄号")
	private String outAcctNo;

	/**
	 * 调整名称
	 */
	@ApiModelProperty(value = "调整名称")
	private String discountName;

	/**
	 * 营销类型
	 */
	private String discountType;

	 private Long validTime;
	 private Long createTime;

}
