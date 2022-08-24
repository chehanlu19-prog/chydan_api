package com.kuye.chydan.service.order.dto.resp.orderbizinfo;


import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.util.StringUtils;
import com.kuye.chydan.service.order.dto.common.*;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/15 15:06
 */
@Data
public class QueryOrderInfoResDto {

	/**
	 * 平台订单号,业务主键
	 */
	@ApiModelProperty(value = "平台订单号,业务主键")
	private String orderId;

	/**
	 * 商户订单号
	 */
	@ApiModelProperty(value = "商户订单号")
	private String outOrderId;

	private String sourceType;
	private String sourceId;

	/**
	 * 请求时间
	 */
	@ApiModelProperty(value = "请求时间")
	private LocalDateTime requestTime;

	/**
	 * 订单来源:10-商户app/11-微信小程序/12商户收银系统/00-woopay应用app
	 */
	@ApiModelProperty(value = "订单来源:10-商户app/11-微信小程序/12商户收银系统/00-woopay应用app")
	private String orderSource;

	/**
	 * 产品码:10-线上支付、20-客户主扫静态码、21-客户主扫动态码、22-客户被扫
	 */
	@ApiModelProperty(value = "产品码:10-线上支付、20-客户主扫静态码、21-客户主扫动态码、22-客户被扫")
	private String productCode;

	/**
	 * 订单类型:00-全款付/10-四次双周付
	 */
	@ApiModelProperty(value = "订单类型:00-全款付/10-四次双周付")
	private String orderType;

	/**
	 * 订单标题
	 */
	@ApiModelProperty(value = "订单标题")
	private String subject;

	/**
	 * 币种
	 */
	@ApiModelProperty(value = "币种")
	private String currency;

	/**
	 * 订单总金额
	 */
	@ApiModelProperty(value = "订单总金额")
	private BigDecimal orderSumAmt;

	/**
	 * 商品信息
	 */
	private List<GoodInfo> goodInfos;

	/**
	 * 客户信息
	 */
	private CustomerInfo customerInfo;

	/**
	 * 商户信息
	 */
	private MerchantInfo merchantInfo;

	/**
	 * 资方信息
	 */
	private FunderInfo funderInfo;

	/**
	 * 通道信息
	 */
	private GalleryInfo galleryInfo;
	/**
	 * 平台编号
	 */
	@ApiModelProperty(value = "平台编号")
	private String platId;

	/**
	 * 禁用分期标识:0-非禁用分期商品、1-禁用分期商品
	 */
	@ApiModelProperty(value = "禁用分期标识:0-非禁用分期商品、1-禁用分期商品")
	private String disableStg;


	/**
	 * 返回地址
	 */
	@ApiModelProperty(value = "返回地址")
	private String returnUrl;

	/**
	 * 中断地址
	 */
	@ApiModelProperty(value = "中断地址")
	private String quitUrl;

	/**
	 * 通知地址
	 */
	@ApiModelProperty(value = "通知地址")
	private String notifyUrl;

	/**
	 * 分期规则编号
	 */
	@ApiModelProperty(value = "分期规则编号")
	private String ruleId;

	/**
	 * 订单超时时间
	 */
	@ApiModelProperty(value = "订单超时时间")
	private String payOrderOvertime;

	/**
	 * 通道超时支付时间
	 */
	@ApiModelProperty(value = "通道超时支付时间")
	private String channelOverTime;

	/**
	 * 订单总调整金额
	 */
	@ApiModelProperty(value = "订单总调整金额")
	private BigDecimal orderSumDiscountAmt;

	/**
	 * 总垫付金额
	 */
	@ApiModelProperty(value = "总垫付金额")
	private BigDecimal loanSumAmt;

	/**
	 * 资金方垫资金额
	 */
	@ApiModelProperty(value = "资金方垫资金额")
	private BigDecimal loanFunderAmt;

	/**
	 * 平台垫付金额
	 */
	@ApiModelProperty(value = "平台垫付金额")
	private BigDecimal loanPlatAmt;

	/**
	 * 订单状态：00 待支付/10 支付中/11 待还款/19 支付失败 /12 已取消 /21 已退款/20 退款中/31-已结清
	 */
	@ApiModelProperty(value = "订单状态：00 待支付/10 支付中/11 待还款/19 支付失败 /12 已取消 /21 已退款/20 退款中/31-已结清")
	private String orderStatus;

	/**
	 * 订单状态描述
	 */
	@ApiModelProperty(value = "订单状态描述")
	private String orderStatusDesc;

	/**
	 * 订单应付金额
	 */
	@ApiModelProperty(value = "订单应付金额")
	private BigDecimal orderPayAmt;

	/**
	 * 订单实付金额
	 */
	@ApiModelProperty(value = "订单实付金额")
	private BigDecimal orderPaidAmt;

	/**
	 * 订单支付时间
	 */
	@ApiModelProperty(value = "订单支付时间")
	private String orderPayTime;

	/**
	 * 借款日期
	 */
	@ApiModelProperty(value = "借款日期")
	private LocalDateTime borrowDate;

	/**
	 * 放款日期
	 */
	@ApiModelProperty(value = "放款日期")
	private LocalDateTime loanDate;

	/**
	 * 商家到账金额
	 */
	@ApiModelProperty(value = "商家到账金额")
	private BigDecimal merchantActualAmt;

	/**
	 * 平台手续费
	 */
	@ApiModelProperty(value = "平台手续费")
	private BigDecimal platFeeAmt;

	/**
	 * 通道手续费
	 */
	@ApiModelProperty(value = "通道手续费")
	private BigDecimal galleryFeeAmt;

	/**
	 * 已退金额
	 */
	@ApiModelProperty(value = "已退金额")
	private BigDecimal refundSumAmt;

	/**
	 * 已退营销金额
	 */
	@ApiModelProperty(value = "已退营销金额")
	private BigDecimal refundDiscountAmt;

	/**
	 * 分润金额
	 */
	@ApiModelProperty(value = "分润金额")
	private BigDecimal benefitFeeAmt;

	/**
	 * 逾期总额
	 */
	@ApiModelProperty(value = "逾期总额")
	private BigDecimal overdueTotalAmt;

	/**
	 * 保证金比例
	 */
	@ApiModelProperty(value = "保证金比例")
	private BigDecimal depositRatio;


	/**
	 * 是否逾期
	 */
	private boolean isOverdue;

	/**
	 * 是否回购
	 */
	private boolean isBuyBack;

	/**
	 * 创建时间
	 */
	@ApiModelProperty(value = "创建时间")
	private LocalDateTime createdTime;

	/**
	 * 最后更新时间
	 */
	@ApiModelProperty(value = "最后更新时间")
	private LocalDateTime updatedTime;

	/**
	 * 扩展信息
	 */
	@ApiModelProperty(value = "扩展信息")
	private JSONObject extInfo;


	/**
	 * 子单信息
	 */
	private List<OrderBizPayDo> orderBizPayDos;

	/**
	 * 节点信息
	 */
	private List<OrderBizNodeDo> orderBizNodeDo;

}
