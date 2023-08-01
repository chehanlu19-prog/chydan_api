package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import com.kuye.chydan.service.order.dto.common.CustomerInfo;
import com.kuye.chydan.service.order.dto.common.GoodInfoList;
import com.kuye.chydan.service.order.dto.common.MerchantInfo;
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
 * @desc 用户订单列表查询
 * @date 2022/8/18 12:17
 */
@Data
@NoArgsConstructor
@ApiModel("用户订单列表查询")
public class OrderInfoListRespDto {


	@ApiModelProperty("订单号")
	private String orderId;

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

	@ApiModelProperty("订单金额")
	private BigDecimal orderAmt;


	@ApiModelProperty("用户已付金额")
	private BigDecimal paidAmt;

	@ApiModelProperty("用户已付金额")
	private BigDecimal payableAmt;

	@ApiModelProperty("创建时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createdTime;

	@ApiModelProperty("支付完成时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime payTime;

	@ApiModelProperty("跳转商家地址")
	private String returnUrl;

	@ApiModelProperty("已退金额")
	private BigDecimal refundAmt;

	@ApiModelProperty("已退营销金额")
	private BigDecimal refundDiscountAmt;


	@ApiModelProperty("用户信息")
	private CustomerInfo customerInfo;

	@ApiModelProperty("商家信息")
	private MerchantInfo merchantInfo;

	@ApiModelProperty("商品信息")
	private List<GoodInfoList> goodInfoList;

	@ApiModelProperty("最近还款日期")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDateTime planPayDate;

	@ApiModelProperty("剩余还款金额")
	private BigDecimal remainPayAmt;

	@ApiModelProperty("剩余期数")
	private Integer remainPeriod;

	@ApiModelProperty("逾期天数")
	private Integer overdueDays;

	@ApiModelProperty("部分退款标识,true为发生过部分退款,反之false")
	private Boolean partRefundFlag;

	@ApiModelProperty(value = "门店id")
	private String storeId;

	@ApiModelProperty(value = "门店名称")
	private String storeName;

//	/**
//	 * 下次还款时间
//	 */
//	@ApiModelProperty(value="下次还款时间")
//	private LocalDate waitRepayDate;

	/**
	 * 下次还款金额
	 */
	@ApiModelProperty(value="下次还款金额")
	private BigDecimal waitRepayAmt;

	@ApiModelProperty(value = "已还期数")
	private Integer paidPeriod;

}
