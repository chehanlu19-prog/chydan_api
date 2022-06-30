package com.sunyard.woopay.service.message.api.feign;


import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.util.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * @author wd
 * @program: woopay
 * @description: 核心feign服务
 * @date 2021-03-23 10:47:51
 * @Version 1.0
 */
@FeignClient(value = "woopay-message-biz",contextId = "888")
public interface MessageNotifyFeign {

}
