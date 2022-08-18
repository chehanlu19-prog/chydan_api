package com.kuye.chydan.service.order.dto.resp.query;

import com.kuye.chydan.service.order.dto.common.GoodInfo;
import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc 支付订单查询—小程序
 * @date 2022/8/18 14:09
 */
@Data
public class QueryByAppRespDto {

	/**
	 * 用户信息
	 */
	private CustomersInfo customerInfo;

	/**
	 * 订单信息
	 */
	private OrdersInfo orderInfo;

	/**
	 * 商户信息
	 */
	private MerchantsInfo merchantInfo;

	/**
	 * 商品信息
	 */
	private GoodInfo goodInfo;
}
