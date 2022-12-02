package com.kuye.chydan.service.order.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @description: 累计数据返回参数
 * @author: ali.lv
 * @create: 2022/8/16 1:56 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CusumDashboardInfoResp {

	/**
	 * 累计四次付下单人数
	 */
	@ApiModelProperty(value="累计四次付下单人数")
	private Integer orderCnt;

	/**
	 * 累计四次付下单客户数
	 */
	@ApiModelProperty(value="累计四次付下单客户数")
	private Integer customerCnt;

	/**
	 * 累计四次付下单金额
	 */
	@ApiModelProperty(value="累计四次付下单金额")
	private BigDecimal orderAmt;

	/**
	 * 累计授信成功用户数
	 */
	@ApiModelProperty(value="累计授信成功用户数")
	private Integer creditSuccCnt;

	/**
	 * 服务费收入
	 */
	@ApiModelProperty(value="服务费收入")
	private BigDecimal feeAmt;

	/**
	 * 贷款总金额
	 */
	@ApiModelProperty(value="服务费收入")
	private BigDecimal loanAmt;

	/**
	 * 累计全平台订单数
	 */
	@ApiModelProperty(value="累计全平台订单数")
	private Integer orderTotalCnt;

	/**
	 * 累计全平台下单人数
	 */
	@ApiModelProperty(value="累计全平台下单人数")
	private Integer custTotalCnt;

	/**
	 * 累计全平台下单金额
	 */
	@ApiModelProperty(value="累计全平台下单金额")
	private BigDecimal orderTotalAmt;

	/**
	 * 曾违约客户数
	 */
	@ApiModelProperty(value="曾违约客户数")
	private Integer overdueCustCnt;

	/**
	 * 曾违约订单数
	 */
	@ApiModelProperty(value="曾违约订单数")
	private Integer overdueOrderCnt;
}
