package com.kuye.chydan.service.market.feign;

import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.market.dto.req.customer.*;
import com.kuye.chydan.service.market.dto.resp.customer.QueryRedPacketRespDto;
import com.kuye.chydan.service.market.dto.resp.customer.ReceiveRedPacketResDto;
import com.kuye.chydan.service.market.dto.resp.customer.RedPacketRespDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2023/02/21 17:34:46
 */
@Component
@FeignClient(value = "chydan-market-biz", contextId = "ChydanMarket1")
public interface ChydanMarketFeign {


	/**
	 * 领红包
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/receiveRedPacket")
	SingleResponse<ReceiveRedPacketResDto> receiveRedPacket(@RequestBody ReceiveRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取用户红包
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/queryRedPacket")
	SingleResponse<QueryRedPacketRespDto> queryRedPacket(@RequestBody QueryRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 调整结果
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/usedAdjust")
	SingleResponse usedAdjust(@RequestBody DiscountReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 核销
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/adjustResult")
	SingleResponse adjustResult(@RequestBody AdjustResultReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询用户红包（我的钱包）
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/findRedPacket")
	SingleResponse<RedPacketRespDto> findRedPacket(@RequestBody QueryRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 核销
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/writeOff")
	SingleResponse writeOffRedPacket(@RequestBody WriteOffReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 退款
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/refund")
	SingleResponse refundRedPacket(@RequestBody WriteOffReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

}
