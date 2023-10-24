//package com.kuye.chydan.service.core.api.feign;
//
//import com.kuye.chydan.common.core.constant.SecurityConstants;
//import com.kuye.chydan.common.core.dto.v2.SingleResponse;
//import com.kuye.chydan.service.core.dto.account.BankAcctListRespDto;
//import com.kuye.chydan.service.core.dto.account.BankAcctReqDto;
//import com.kuye.chydan.service.core.dto.req.AcctFundRechargeDto;
//import com.kuye.chydan.service.core.dto.req.FunderWithdrawReqDto;
//import com.kuye.chydan.service.core.dto.req.QueryFunderReqDto;
//import com.kuye.chydan.service.core.dto.resp.AcctInfoRespDto;
//import com.kuye.chydan.service.core.dto.resp.FunderRechargeRespContent;
//import com.kuye.chydan.service.core.dto.resp.FunderWithdrawRespDto;
//import com.kuye.chydan.service.core.dto.resp.OrderLogFundRes;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestHeader;
//import org.springframework.web.bind.annotation.RequestParam;
//
///**
// * @author ：hwx
// * @date ：Created in 2022/8/31 15:08
// * @description：
// * @modified By：
// * @version:
// */
//@FeignClient(name = "woopay-core-biz", contextId = "chydan-core-funder")
//public interface ChydanFunderFeign {
//
//    /**
//     * 资方提现
//     * @param reqDto
//     * @param from
//     * @return
//     */
//    @PostMapping(value = "/core/funder/acct/withdraw")
//    SingleResponse<FunderWithdrawRespDto> funderWithdraw(@RequestBody FunderWithdrawReqDto reqDto,@RequestHeader(SecurityConstants.FROM) String from);
//
//    /**
//     * 资方充值
//     * @param reqDto
//     * @param from
//     * @return
//     */
//    @PostMapping(value = "/core/funder/acct/recharge")
//    SingleResponse<FunderRechargeRespContent> recharge(@RequestBody AcctFundRechargeDto reqDto,@RequestHeader(SecurityConstants.FROM) String from);
//
//    /**
//     * 资方账户信息查询
//     * @param dto
//     * @param from
//     * @return
//     */
//    @PostMapping(value = "/core/funder/acct/query")
//    AcctInfoRespDto queryFunderAccount(QueryFunderReqDto dto,@RequestHeader(SecurityConstants.FROM) String from);
//
//    /**
//     *
//     * @param reqDto
//     * @param from
//     * @return
//     */
//    @PostMapping(value = "/core/funder/bankacct/query")
//    SingleResponse<BankAcctListRespDto> queryBankAcct(@RequestBody BankAcctReqDto reqDto,@RequestHeader(SecurityConstants.FROM) String from);
//
//	@PostMapping("/core/funder/withdrawandrecharge/query")
//	SingleResponse<OrderLogFundRes> queryFunderWithdrawAndRecharge(@RequestParam("outOrderId") String outOrderId, @RequestHeader(SecurityConstants.FROM) String from);
//
//
//}
