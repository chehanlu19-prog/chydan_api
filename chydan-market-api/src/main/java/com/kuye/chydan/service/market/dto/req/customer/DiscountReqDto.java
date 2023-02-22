package com.kuye.chydan.service.market.dto.req.customer;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

 /**
  * @Description 
  *   @Author lvzhen
  *   @Date 2023/02/21 17:44:36
  *  @version 1.0
  */
@Data
public class DiscountReqDto {
	/**
	 * 调整流水编号
	 */
	@ApiModelProperty(value="调整流水编号")
	private String discountMktId;

	/**
	 * 状态
	 */
	@ApiModelProperty(value="状态")
	private String status;

	/**
	 * 实际调整金额
	 */
	@ApiModelProperty(value="实际调整金额")
	private String actualDiscountAmt;

	/**
	 * 类型
	 */
	@ApiModelProperty(value="营销类型 coupon-优惠券 vouche-折扣立减")
	private String discountType;

	 /**
	  * 结果：SUCCESS；ORDER_MKT_USERD
	  */
	private String result;
}
