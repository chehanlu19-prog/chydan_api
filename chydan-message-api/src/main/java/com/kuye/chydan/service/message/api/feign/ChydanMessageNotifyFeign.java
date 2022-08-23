package com.kuye.chydan.service.message.api.feign;

import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.service.message.dto.MessageNotifyReqDto;
import com.kuye.chydan.service.message.dto.MessageNotifyRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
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
@FeignClient(value = "chydan-message-biz",contextId = "chydan-message-1")
@Component
public interface ChydanMessageNotifyFeign {
    /**
     * 发送消息通知
     *
     * @param messageNotifyRequest
     * @return
     */
    @PostMapping("/message/notify/sendNotify")
	R sendNotify(@RequestBody MessageNotifyRequestDto messageNotifyRequest, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/message/status/notify/inner")
	R getMessageStatus(@RequestBody MessageNotifyReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);
}
