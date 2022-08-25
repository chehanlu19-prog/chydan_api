package com.kuye.chydan.service.order.dto.req.discount;

import com.kuye.chydan.common.core.annotation.NotNull;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Description 营销调整
 * @Author : ali.lv
 * @Date : 2021/11/26 16:33
 * @Version : 1.0
 */
@Data
@ApiModel(value = "营销调整")
public class DiscountListDto {
	/**
	 * 调整流水编号
	 */
	@NotNull
	@ApiModelProperty(value="调整流水编号")
	private String discountMktId;

	/**
	 * 调整金额
	 */
	@NotNull
	@ApiModelProperty(value="调整金额")
	private String discountAmt;

	/**
	 * 调整活动编号
	 */
	@NotNull
	@ApiModelProperty(value="调整活动编号")
	private String activityId;

	/**
	 * 出账帐薄号
	 */
	@ApiModelProperty(value="出账帐薄号")
	private String outAcctNo;

	/**
	 * 调整名称
	 */
	@ApiModelProperty(value="调整名称")
	private String discountName;

	/**
	 * 营销类型
	 */
	@ApiModelProperty(value="营销类型")
	private String discountType;
}
