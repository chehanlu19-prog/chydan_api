package com.kuye.chydan.service.order.feign;


import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.order.dto.payment.PaymentInfo;
import com.kuye.chydan.service.order.dto.req.AcctEsealEntInfoDto;
import com.kuye.chydan.service.order.dto.req.account.ElecAcctQueryReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.*;
import com.kuye.chydan.service.order.dto.req.query.PayingQueryOrderReqDto;
import com.kuye.chydan.service.order.dto.resp.query.PayingQueryOrderRespDto;
import com.kuye.chydan.service.order.dto.resp.query.QueryByAppRespDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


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


	/**
	 * 电子账户查询
	 *
	 * @param elecAcctQueryReqDto
	 * @return
	 */
	//TODO 没有这个接口
	@PostMapping("/elec/acct/query")
	R queryElecAcct(@RequestBody ElecAcctQueryReqDto elecAcctQueryReqDto);


	/**
	 * 调上上签接口
	 *
	 * @return
	 */
	//TODO 没有这个接口
	@PostMapping(value = "/order/eseal/bestSign")
	R bestSign(@RequestBody BestSignReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 上上签下载签章图片至文件服务器
	 *
	 * @return
	 */
	//TODO 没有这个接口
	@PostMapping(value = "/order/eseal/signatureImageDownload")
	R signatureImageDownload(@RequestParam("account") String account);

	/**
	 * 批量下载企业签章信息
	 *
	 * @return
	 */
	//TODO 没有这个接口
	@PostMapping("/order/eseal/download/batch")
	R<List<AcctEsealEntInfoDto>> downloadEntEsealBatch(@RequestBody List<AcctEsealEntInfoDto> list, @RequestHeader(SecurityConstants.FROM) String from);


}
