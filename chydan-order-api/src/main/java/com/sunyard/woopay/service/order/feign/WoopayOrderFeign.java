package com.sunyard.woopay.service.order.feign;


import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.util.R;
import com.sunyard.woopay.service.order.dto.req.orderbizinfo.CreateOrderReq;
import com.sunyard.woopay.service.order.dto.req.orderbizinfo.CustomerLoginReqDto;
import com.sunyard.woopay.service.order.dto.req.orderbizinfo.QueryByAppReq;
import com.sunyard.woopay.service.order.dto.req.orderbizinfo.QueryPagingOrderReq;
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
@FeignClient(value = "chydan-order-biz", contextId = "99")
public interface WoopayOrderFeign {

	@PostMapping("/api/order/pay/create")
	R createOrder(@RequestBody CreateOrderReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/setCusotmer")
	R customerOrder(@RequestBody CustomerLoginReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/pay/paging/query")
	R QuerypayListByApp(@RequestBody QueryPagingOrderReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/pay/queryByApp")
	R queryDetailByApp(@RequestBody QueryByAppReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);


}
