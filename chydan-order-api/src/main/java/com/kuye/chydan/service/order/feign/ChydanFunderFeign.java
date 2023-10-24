package com.kuye.chydan.service.order.feign;

import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.common.core.util.Rresult;
import com.kuye.chydan.service.order.dto.req.account.AcctFundRechargeDto;
import com.kuye.chydan.service.order.dto.req.account.BankAcctReqDto;
import com.kuye.chydan.service.order.dto.req.account.FunderWithdrawReqDto;
import com.kuye.chydan.service.order.dto.req.account.QueryFunderReqDto;
import com.kuye.chydan.service.order.dto.resp.account.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ：hwx
 * @date ：Created in 2022/8/31 15:08
 * @description：
 * @modified By：
 * @version:
 */
@FeignClient(name = "chydan-order-biz", contextId = "chydan-order-funder")
public interface ChydanFunderFeign {

    /**
     * 资方提现
     * @param reqDto
     * @param from
     * @return
     */
    @PostMapping(value = "/api/account/funder/withdraw")
    SingleResponse<FunderWithdrawRespDto> funderWithdraw(@RequestBody FunderWithdrawReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 资方充值
     * @param reqDto
     * @param from
     * @return
     */
    @PostMapping(value = "/api/account/funder/recharge")
    SingleResponse<FunderRechargeRespContent> recharge(@RequestBody AcctFundRechargeDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 资方账户信息查询
     * @param dto
     * @param from
     * @return
     */
    @PostMapping(value = "/api/account/funder/query")
    AcctInfoRespDto queryFunderAccount(QueryFunderReqDto dto, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     *
     * @param reqDto
     * @param from
     * @return
     */
    @PostMapping(value = "/api/account/funder/bankacct/query")
    SingleResponse<BankAcctListRespDto> queryBankAcct(@RequestBody BankAcctReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/account/funder/withdrawandrecharge/query")
    SingleResponse<OrderLogFundRes> queryFunderWithdrawAndRecharge(@RequestParam("outOrderId") String outOrderId, @RequestHeader(SecurityConstants.FROM) String from);

}
