package com.sunyard.woopay.service.order.feign;




import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.util.R;
import com.sunyard.woopay.service.order.dto.req.OrderLinkCustomerReqDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author li.xiang
 * @program: woopay
 * @description: 订单feign服务
 * @date 2021-11-29 10:56:45
 * @Version 1.0
 */
@Component
@FeignClient(value = "woopay-order-biz", contextId = "99")
public interface WoopayOrderFeign {

	@PostMapping("/orderlogpay/setCusotmer")
	R customerOrder(@RequestBody OrderLinkCustomerReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);


}
