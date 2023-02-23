package com.kuye.chydan.service.market.dto.req.customer;

import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2023/02/21 17:44:36
 */
@Data
public class AdjustResultReqDto implements ApiReqContentDto {
	/**
	 * 调整流水编号
	 */
	@ApiModelProperty(value = "调整流水编号")
	private String discountMktId;

	/**
	 * 状态
	 */
	@ApiModelProperty(value = "状态")
	private String status;

	/**
	 * 实际调整金额
	 */
	private String discountAmt;
	/**
	 * 实际调整金额
	 */
	@ApiModelProperty(value = "实际调整金额")
	private String actualDiscountAmt;

	/**
	 * 类型
	 */
	@ApiModelProperty(value = "营销类型 coupon-优惠券 vouche-折扣立减,RED_PACKET-红包")
	private String discountType;

	/**
	 * 结果：SUCCESS；ORDER_MKT_USERD
	 */
	private String result;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
