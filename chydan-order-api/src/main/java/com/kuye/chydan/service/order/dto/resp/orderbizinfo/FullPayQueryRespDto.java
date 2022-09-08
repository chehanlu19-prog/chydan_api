package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import com.kuye.chydan.service.order.dto.common.CustomerInfo;
import com.kuye.chydan.service.order.dto.common.GoodInfoList;
import com.kuye.chydan.service.order.dto.common.MerchantInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author taoye
 * @version 1.0
 * @desc 全额支付结果查询
 * @date 2022/8/29 9:37
 */
@Data
@ApiModel("全额支付结果查询")
public class FullPayQueryRespDto {

	/**
	 * 平台订单号,业务主键
	 */
	@ApiModelProperty(value = "平台订单号,业务主键")
	private String orderId;

	/**
	 * 订单类型
	 */
	@ApiModelProperty(value = "订单类型")
	private String orderType;

	/**
	 * 订单来源
	 */
	@ApiModelProperty(value = "订单来源")
	private String orderSource;

	/**
	 * 订单状态：00 待支付/10 支付中/11 待还款/19 支付失败 /12 已取消 /21 已退款/20 退款中/31-已结清
	 */
	@ApiModelProperty(value = "订单状态：00 待支付/10 支付中/11 待还款/19 支付失败 /12 已取消 /21 已退款/20 退款中/31-已结清")
	private String orderStatus;

	@ApiModelProperty("产品码 线上支付,线下扫码")
	private String productCode;

	/**
	 * 订单标题
	 */
	@ApiModelProperty(value = "订单标题")
	private String subject;

	/**
	 * 优惠金额
	 */
	@ApiModelProperty(value = "优惠金额")
	private BigDecimal discountAmt;

	/**
	 * 订单金额
	 */
	@ApiModelProperty(value = "订单金额")
	private BigDecimal orderAmt;

	/**
	 * 用户已付金额
	 */
	@ApiModelProperty(value = "用户已付金额")
	private BigDecimal paidAmt;

	/**
	 * 用户应付金额
	 */
	@ApiModelProperty(value = "用户应付金额")
	private BigDecimal payableAmt;
	/**
	 * 请求时间
	 */
	@ApiModelProperty(value = "创建时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createdTime;

	/**
	 * 支付完成时间 非必填
	 */
	@ApiModelProperty(value = "支付完成时间 非必填")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime payTime;

	/**
	 * 返回地址
	 */
	@ApiModelProperty(value = "返回地址 非必填")
	private String returnUrl;

	@ApiModelProperty("已退金额")
	private BigDecimal refundAmt;

	@ApiModelProperty("已退营销金额金额")
	private BigDecimal refundDiscountAmt;




	/**
	 * 商品信息
	 */
	@ApiModelProperty(value = "提示信息 非必填")
	private List<GoodInfoList> goodInfo;

	/**
	 * 提示信息
	 */
	@ApiModelProperty(value = "提示信息 非必填")
	private String tips;

	/**
	 * 客户信息
	 */
	@ApiModelProperty(value = "客户信息")
	private CustomerInfo customerInfo;

	/**
	 * 商户信息
	 */
	@ApiModelProperty(value = "商户信息")
	private MerchantInfo merchantInfo;


}
