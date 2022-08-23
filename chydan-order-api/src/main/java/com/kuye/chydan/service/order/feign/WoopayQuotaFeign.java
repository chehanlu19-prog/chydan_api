package com.kuye.chydan.service.order.feign;


import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.service.order.dto.req.QuotaQueryReq;
import com.kuye.chydan.service.order.dto.resp.UserQuotaResp;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * @author li.xiang
 * @program: woopay
 * @description: 商户/客户额度feign服务
 * @date 2021-11-29 10:56:45
 * @Version 1.0
 */
@Component
@FeignClient(value = "woopay-order-biz", contextId = "WoopayOrderQuotaFeign")
public interface WoopayQuotaFeign {

	@PostMapping("/api/quota/queryQuota")
	R<UserQuotaResp> queryQuota(@RequestBody QuotaQueryReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

}
