package com.kuye.chydan.service.message.api.feign;

import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.constant.Rresult;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.message.dto.AsyncReqDto;
import com.kuye.chydan.service.message.dto.MessageNotifyRequestDto;
import com.kuye.chydan.service.message.dto.MessageSendNotifyRequestDto;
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
@FeignClient(value = "chydan-message-biz",contextId = "chydan-message-1")
public interface ChydanMessageNotifyFeign {

	/**
	 * 发送消息通知
	 *
	 * @param messageNotifyRequest
	 * @return
	 */
	@PostMapping("/message/notify/sendNotify")
	R sendNotify(@RequestBody MessageNotifyRequestDto messageNotifyRequest, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 发送消息通知
	 * @return
	 */
	@PostMapping("new/message/notify/sendNotify")
	SingleResponse sendMessage(@RequestBody MessageSendNotifyRequestDto messageSendNotifyRequestDto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 短信平台通知结果-重构后
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/new/message/async/notify/result")
	Rresult asyncNotifyRes(@RequestBody AsyncReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);
}
