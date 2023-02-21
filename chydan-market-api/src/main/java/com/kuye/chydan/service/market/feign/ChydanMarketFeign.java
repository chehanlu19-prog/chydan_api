package com.kuye.chydan.service.market.feign;

import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.market.dto.req.customer.QueryRedPacketReqDto;
import com.kuye.chydan.service.market.dto.resp.customer.QueryRedPacketRespDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

 /**
  * @Description 
  *   @Author lvzhen
  *   @Date 2023/02/21 17:34:46
  *  @version 1.0
  */
@Component
@FeignClient(value = "chydan-market-biz", contextId = "ChydanMarket1")
public interface ChydanMarketFeign {
	 /**
	  * 获取用户红包
	  * @param req
	  * @param from
	  * @return
	  */
	@PostMapping("/api/market/queryRedPacket")
	SingleResponse<QueryRedPacketRespDto> queryRedPacket(@RequestBody QueryRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	 /**
	  * 调整结果
	  * @param req
	  * @param from
	  * @return
	  */
	 @PostMapping("/api/market/adjustResult")
	 SingleResponse<QueryRedPacketRespDto> adjustResult(@RequestBody QueryRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

 }
