package com.kuye.chydan.service.order.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author ：hwx
 * @date ：Created in 2022/6/13 19:17
 * @description：商户账户管理-交易退款累计
 * @modified By：
 * @version:
 */
@Data
public class QueryPendFundDto {

    @ApiModelProperty(value = "交易金额")
    private BigDecimal tradAmount;

	@ApiModelProperty(value = "平台手续费金额")
	private BigDecimal platFeeAmount;

	@ApiModelProperty(value = "通道手续费金额")
	private BigDecimal galleryFeeAmount;

    @ApiModelProperty(value = "交易笔数")
    private String tradNum;

    @ApiModelProperty(value = "退款金额")
    private BigDecimal refundAmount;

	@ApiModelProperty(value = "退通道手续费金额")
	private BigDecimal refundGalleryFeeAmount;

    @ApiModelProperty(value = "退款笔数")
    private String refundNum;

	@ApiModelProperty(value = "净值")
	private BigDecimal cleanAmount;

}
