package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author taoye
 * @version 1.0
 * @desc 支付订单查询—小程序
 * @date 2022/8/18 14:09
 */
@Data
@NoArgsConstructor
public class QueryByAppRespDto {

	/**
	 * 用户信息
	 */
	private CustomersInfo customerInfo;

	/**
	 * 订单信息
	 */
	private OrderInfo orderInfo;

	/**
	 * 商户信息
	 */
	private MerchantInfo merchantInfo;

	/**
	 * 商品信息
	 */
	private List<GoodInfo> goodInfo;

	/**
	 * 分期信息
	 */
	private List<PayInfo> payInfo;

	/**
	 * 分期信息
	 */
	@NoArgsConstructor
	@Data
	public static class PayInfo {

		/**
		 * 支付单号
		 */
		private String payOrderId;

		/**
		 * 序号
		 */
		private Integer seqno;

		/**
		 * 支付状态
		 */
		private String status;

		/**
		 * 支付方式
		 */
		private String payType;

		/**
		 * 计划付款金额
		 */
		private BigDecimal planPayAmt;

		/**
		 * 计划付款时间
		 */
		@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
		private LocalDateTime planPayDate;

		/**
		 * 支付金额
		 */
		private BigDecimal payAmt;

		/**
		 * 支付时间
		 */
		@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
		private LocalDateTime payTime;

		/**
		 * 已退金额
		 */
		private BigDecimal refundAmt;

		/**
		 * 优惠金额
		 */
		private BigDecimal discountAmt;

		/**
		 * 已退营销金额
		 */
		private BigDecimal refundDiscountAmt;

	}

	/**
	 * 商品信息
	 */
	@NoArgsConstructor
	@Data
	public static class GoodInfo {

		/**
		 * 商品名称
		 */
		private String goodName;

		/**
		 * 商品价格
		 */
		private Integer goodPrice;

		/**
		 * 数量
		 */
		private Integer quantity;

		/**
		 * 商品图片
		 */
		private String goodImage;

		/**
		 * 品牌名称
		 */
		private String mrchntName;

		/**
		 * 商品类目
		 */
		private String goodsCategory;

		/**
		 * 商品Id
		 */
		private String goodId;
	}

	/**
	 * 商户信息
	 */
	@NoArgsConstructor
	@Data
	public static class MerchantInfo {

		/**
		 * 商户号
		 */
		private String merchantId;

		/**
		 * 商户名称
		 */
		private String merchantName;

		/**
		 * 商家小程序id
		 */
		private String appId;
	}

	/**
	 * 订单信息
	 */
	@Data
	@NoArgsConstructor
	public static class OrderInfo {

		/**
		 * 订单号
		 */
		private String orderId;

		/**
		 * 外部订单号
		 */
		private String outOrderId;

		/**
		 * 订单状态
		 */
		private String orderStatus;

		/**
		 * 订单标题
		 */
		private String subject;

		/**
		 * 订单金额
		 */
		private BigDecimal orderAmt;

		/**
		 * 优惠金额
		 */
		private BigDecimal discountAmt;

		/**
		 * 用户已付金额
		 */
		private BigDecimal paidAmt;

		/**
		 * 用户应付金额
		 */
		private BigDecimal payableAmt;

		/**
		 * 创建时间
		 */
		@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
		private LocalDateTime createTime;

		/**
		 * 支付完成时间
		 */
		@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
		private LocalDateTime paidTime;
	}

	/**
	 * 用户信息
	 */
	@NoArgsConstructor
	@Data
	public static class CustomersInfo {

		/**
		 * 客户Id
		 */
		private String customerId;

		/**
		 * 客户名称
		 */

		private String customerName;
	}
}
