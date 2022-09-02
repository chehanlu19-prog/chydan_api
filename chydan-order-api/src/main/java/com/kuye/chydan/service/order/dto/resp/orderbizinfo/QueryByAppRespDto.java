package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import com.kuye.chydan.service.order.dto.common.CustomerInfo;
import com.kuye.chydan.service.order.dto.common.DeferredPayInfo;
import com.kuye.chydan.service.order.dto.common.DiscountInfo;
import com.kuye.chydan.service.order.dto.common.GoodInfo;
import com.kuye.chydan.service.order.dto.common.MerchantInfo;
import com.kuye.chydan.service.order.dto.common.OrderInfo;
import lombok.Data;
import lombok.NoArgsConstructor;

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
	private CustomerInfo customerInfo;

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
	private List<DeferredPayInfo> payInfo;

	private List<DiscountInfo> discountInfos;
}
