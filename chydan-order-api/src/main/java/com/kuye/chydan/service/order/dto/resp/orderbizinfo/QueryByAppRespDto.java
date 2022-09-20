package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import com.kuye.chydan.service.order.dto.common.CustomerInfo;
import com.kuye.chydan.service.order.dto.common.DiscountInfoList;
import com.kuye.chydan.service.order.dto.common.GoodInfoList;
import com.kuye.chydan.service.order.dto.common.MerchantInfo;
import com.kuye.chydan.service.order.dto.common.PayInfoList;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author taoye
 * @version 1.0
 * @desc 订单查询—小程序
 * @date 2022/8/18 14:09
 */
@Data
@NoArgsConstructor
@ApiModel("订单查询—小程序")
public class QueryByAppRespDto {


	@ApiModelProperty("订单号")
	private String orderId;

	@ApiModelProperty("外部订单号")
	private String outOrderId;

	@ApiModelProperty("订单类型")
	private String orderType;

	@ApiModelProperty("订单来源")
	private String orderSource;

	@ApiModelProperty("订单状态")
	private String orderStatus;

	@ApiModelProperty("产品码 线上支付,线下扫码")
	private String productCode;

	@ApiModelProperty("订单标题")
	private String subject;

	@ApiModelProperty("优惠金额")
	private BigDecimal discountAmt;

	@ApiModelProperty("订单总金额")
	private String orderAmt;

	@ApiModelProperty("用户已付金额")
	private BigDecimal paidAmt;

	@ApiModelProperty("用户应付金额")
	private BigDecimal payableAmt;

	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@ApiModelProperty("创建时间")
	private LocalDateTime createdTime;

	@ApiModelProperty("支付完成时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime payTime;

	@ApiModelProperty("跳转商家地址")
	private String returnUrl;

	@ApiModelProperty("已退金额")
	private BigDecimal refundAmt;

	@ApiModelProperty("已退营销金额金额")
	private BigDecimal refundDiscountAmt;

	/**
	 * 分期信息
	 */
	@ApiModelProperty("分期信息")
	private List<PayInfoList> payInfoList;

	/**
	 * 用户信息
	 */
	@ApiModelProperty("用户信息")
	private CustomerInfo customerInfo;

	/**
	 * 商户信息
	 */
	@ApiModelProperty("商户信息")
	private MerchantInfo merchantInfo;

	/**
	 * 商品信息
	 */
	@ApiModelProperty("商品信息")
	private List<GoodInfoList> goodInfoList;

	@ApiModelProperty("营销调整信息")
	private List<DiscountInfoList> discountInfoList;

	@ApiModelProperty("禁用分期标识")
	private String disableStg;

	@ApiModelProperty("首付款营销金额,订单优惠取得字段")
	private BigDecimal firstDiscountAmt;

	@ApiModelProperty("订单金额-收付款营销金额")
	private BigDecimal orderSumAmt;

	@ApiModelProperty("合同名称")
	private String contractName;

}
