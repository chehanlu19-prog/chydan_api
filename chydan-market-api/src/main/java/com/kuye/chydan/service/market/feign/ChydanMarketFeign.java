package com.kuye.chydan.service.market.feign;

import com.kuye.chydan.common.core.constant.Rresult;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.market.dto.req.customer.*;
import com.kuye.chydan.service.market.dto.req.settle.SettlePayResultReqDto;
import com.kuye.chydan.service.market.dto.resp.customer.FindRedPacketRespDto;
import com.kuye.chydan.service.market.dto.resp.customer.GetBestRedPacketRespDto;
import com.kuye.chydan.service.market.dto.resp.customer.ReceiveRedPacketResDto;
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
	@PostMapping("/api/market/redpacket/receive")
	Rresult<ReceiveRedPacketResDto> receiveRedPacket(@RequestBody ReceiveRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取用户红包
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/redpacket/getbest")
	Rresult<GetBestRedPacketRespDto> getBestRedPacket(@RequestBody GetBestRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 调整结果
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/redpacket/adjust/result")
	Rresult adjustResult(@RequestBody AdjustResultReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询用户红包（我的钱包）
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/redpacket/find")
	Rresult<FindRedPacketRespDto> findRedPacket(@RequestBody FindRedPacketReqDto req, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 核销
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/redpacket/writeOff")
	Rresult writeOffRedPacket(@RequestBody WriteOffReqDto req, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 结算结果通知
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/settle/pay/result")
	Rresult settlePayResult(@RequestBody SettlePayResultReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 结算退款结果通知
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/market/settle/refund/result")
	Rresult settleRefundResult(@RequestBody SettlePayResultReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

}
