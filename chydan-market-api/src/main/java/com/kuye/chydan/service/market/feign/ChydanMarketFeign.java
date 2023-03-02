package com.kuye.chydan.service.market.feign;

import com.kuye.chydan.common.core.constant.Rresult;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.service.market.config.FeignConfig;
import com.kuye.chydan.service.market.dto.req.customer.AdjustResultReqDto;
import com.kuye.chydan.service.market.dto.req.customer.FindRedPacketReqDto;
import com.kuye.chydan.service.market.dto.req.customer.GetBestRedPacketReqDto;
import com.kuye.chydan.service.market.dto.req.customer.ReceiveRedPacketReqDto;
import com.kuye.chydan.service.market.dto.req.customer.WriteOffReqDto;
import com.kuye.chydan.service.market.dto.req.settle.SettlePayResultReqDto;
import com.kuye.chydan.service.market.dto.req.user.PageReq;
import com.kuye.chydan.service.market.dto.req.user.UserAuthReq;
import com.kuye.chydan.service.market.dto.req.user.UserBindRedReq;
import com.kuye.chydan.service.market.dto.req.user.UserIncomeDetailReq;
import com.kuye.chydan.service.market.dto.req.user.UserIncomeReq;
import com.kuye.chydan.service.market.dto.req.user.UserPhoneReq;
import com.kuye.chydan.service.market.dto.req.user.UserScanReq;
import com.kuye.chydan.service.market.dto.req.user.WechatUserLoginReq;
import com.kuye.chydan.service.market.dto.resp.customer.FindRedPacketRespDto;
import com.kuye.chydan.service.market.dto.resp.customer.GetBestRedPacketRespDto;
import com.kuye.chydan.service.market.dto.resp.customer.ReceiveRedPacketResDto;
import com.kuye.chydan.service.market.dto.resp.user.UserLoginResp;
import io.swagger.annotations.ApiOperation;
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
@FeignClient(value = "chydan-market-biz", contextId = "ChydanMarket1", configuration = FeignConfig.class)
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


	@PostMapping("market/wxservercode/login")
	@ApiOperation("推广员静默")
	Rresult<UserLoginResp> userLogin(@RequestBody WechatUserLoginReq wxLoginReq,
									 @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("market/wxservercode/query")
	@ApiOperation("查询推广员信息")
	Rresult userQuery(@RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("market/wxservercode/getVerifyCode")
	@ApiOperation("获取手机验证码")
	Rresult getVerifyCode(@RequestBody UserPhoneReq req, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("market/wxservercode/agreement")
	@ApiOperation("协议查询")
	Rresult agreement(@RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("market/wxservercode/auth")
	@ApiOperation("灵活用工认证")
	Rresult auth(@RequestBody UserAuthReq req, @RequestHeader(SecurityConstants.FROM) String from);


	@PostMapping("market/wxservercode/bind")
	@ApiOperation("绑定空白红包码")
	Rresult bind(@RequestBody UserBindRedReq req, @RequestHeader(SecurityConstants.FROM) String from);


	@PostMapping("market/wxservercode/get/redPacket")
	@ApiOperation("领取红包码")
	Rresult get(@RequestHeader(SecurityConstants.FROM) String from);


	@PostMapping("market/wxservercode/query/income")
	@ApiOperation("查看收益")
	Rresult queryIncome(@RequestBody UserIncomeReq req, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("market/wxservercode/settle/list")
	@ApiOperation("结算明细查询")
	Rresult settleList(@RequestBody PageReq req , @RequestHeader(SecurityConstants.FROM) String from);


	@PostMapping("market/wxservercode/wxconfig")
	@ApiOperation("微信配置信息获取")
	Rresult wxconfig(@RequestBody UserScanReq req, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("market/wxservercode/query/income/detail")
	@ApiOperation("查看每天具体收益")
	Rresult incomeDetail(@RequestBody UserIncomeDetailReq req, @RequestHeader(SecurityConstants.FROM) String from);
}
