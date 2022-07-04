package com.sunyard.woopay.service.core.api.feign;


import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.util.R;
import com.sunyard.woopay.service.core.dto.req.CustomerLoginDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


/**
 * @description: 核心feign
 * @author: jiaB.Jin
 * @create: 2021-11-24 16:09
 **/
@FeignClient(name = "woopay-core-biz", contextId = "1")
@Component
public interface CoreFeign {

	@PostMapping(value = "/core/customer/login")
	R customerLogin(@RequestBody CustomerLoginDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

}
