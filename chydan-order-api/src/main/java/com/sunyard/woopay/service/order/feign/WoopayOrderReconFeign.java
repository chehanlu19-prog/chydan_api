package com.sunyard.woopay.service.order.feign;


import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.util.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

/**
 * @author li.xiang
 * @program: woopay
 * @description: 订单feign服务
 * @date 2021-11-29 10:56:45
 * @Version 1.0
 */
@Component
@FeignClient(value = "woopay-order-biz", contextId = "woopayOrderReconFeign")
public interface WoopayOrderReconFeign {

    @RequestMapping(value = "/ord/recon/actualRecon")
	R<Boolean> actualRecon(@RequestParam("reconDate") String reconDate, @RequestHeader(SecurityConstants.FROM) String from);

}
