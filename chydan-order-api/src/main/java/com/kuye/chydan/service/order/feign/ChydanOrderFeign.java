package com.kuye.chydan.service.order.feign;


import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.order.dto.payment.PaymentInfo;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.*;
import com.kuye.chydan.service.order.dto.req.query.PayingQueryOrderReqDto;
import com.kuye.chydan.service.order.dto.resp.query.PayingQueryOrderRespDto;
import com.kuye.chydan.service.order.dto.resp.query.QueryByAppRespDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


/**
 * @author li.xiang
 * @program: woopay
 * @description: 订单feign服务
 * @date 2021-11-29 10:56:45
 * @Version 1.0
 */
@Component
@FeignClient(value = "chydan-order-biz", contextId = "chydan-order-1")
public interface ChydanOrderFeign {

	/**
	 * 首款支付结果查询
	 *
	 * @param req
	 * @return
	 */
	@PostMapping("/api/order/firstpay/result/query")
	R firstPayResultQuery(@RequestBody FirstPayResultQueryReq req);

	@PostMapping("/api/order/pay/create")
	SingleResponse createOrder(@RequestBody CreateOrderReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/setCusotmer")
	SingleResponse customerOrder(@RequestBody CustomerLoginReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/pay/paging/query")
	R QuerypayListByApp(@RequestBody QueryPagingOrderReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/pay/queryByApp")
	R queryDetailByApp(@RequestBody QueryByAppReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 首款微信支付
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/api/payment/firstpay/wx")
	SingleResponse<JSONObject> firstPayWX(@RequestBody PaymentInfo reqDto);

	/**
	 * 用户订单列表查询
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/api/order/customer/list")
	SingleResponse<PayingQueryOrderRespDto> customerOrderList(@RequestBody PayingQueryOrderReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 支付订单查询—小程序
	 *
	 * @param req
	 * @return
	 */
	@PostMapping(value = "/api/order/pay/queryByApp/inner")
	SingleResponse<QueryByAppRespDto> payQueryByApp(@RequestBody QueryByAppReq req, @RequestHeader(SecurityConstants.FROM) String from);
}
