package com.kuye.chydan.service.order.feign;

import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.Page;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.order.dto.BankAcctBindInfoDto;
import com.kuye.chydan.service.order.dto.account.CollectionPo;
import com.kuye.chydan.service.order.dto.account.QueryAcctInfoReq;
import com.kuye.chydan.service.order.dto.account.QueryAcctInfoRespInfo;
import com.kuye.chydan.service.order.dto.account.SettleBalanceReqDto;
import com.kuye.chydan.service.order.dto.req.account.*;
import com.kuye.chydan.service.order.dto.resp.account.AcctBookInfoResp;
import com.kuye.chydan.service.order.dto.resp.account.BookQueryRespDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ：hwx
 * @date ：Created in 2022/8/29 15:15
 * @description：账户feign
 * @modified By：
 * @version:
 */
@Component
@FeignClient(value = "chydan-order-biz", contextId = "ChydanAcctFeign")
public interface ChydanAcctFeign {

    /**
     * 查询资方账户信息
     * @param reqDto
     * @param from
     * @return
     */
    @PostMapping("/api/account/queryFunder")
    SingleResponse<List<QueryAcctInfoRespInfo>> queryQuota(@RequestBody QueryAcctInfoReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 查询资方账户信息
     * @param reqDto
     * @param from
     * @return
     */
    @PostMapping("/api/account/queryAcctBookById")
    SingleResponse<BookQueryRespDto> queryAcctBookById(@RequestBody BookQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 提现-账户(账簿)内划转 冻结转可用 可用转冻结
     * @param transElecDto
     * @param from
     * @return
     */
    @PostMapping("/api/account/withdraw/transAcctBooK")
    SingleResponse transAcctBooK(@RequestBody TransElecDto transElecDto,@RequestHeader(SecurityConstants.FROM)String from);

    /**
     * 充值/提现 记账
     * @param amtTradeAcctReqDto
     * @param from
     * @return
     */
    @PostMapping("/api/account/withdraw/withRechargeAcctBooK")
    SingleResponse withRechargeAcctBooK(@RequestBody AmtTradeAcctReqDto amtTradeAcctReqDto, @RequestHeader(SecurityConstants.FROM)String from);

    /**
     * 电子账簿查询
     *
     * @param acctNo
     * @param bookType
     * @return
     */
    @RequestMapping("/api/account/book/findOne")
    SingleResponse<ElecBookPo> findOne(@RequestParam("acctNo") String acctNo, @RequestParam("bookType") String bookType, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 查询账户列表
     * @param req
     * @param from
     * @return
     */
    @PostMapping("/api/account/listAccts")
    SingleResponse<List<AcctInfoMainDto>> listAccts(@RequestBody QueryAcctInfoReq req, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 查询账簿列表
     * @param req
     * @param from
     * @return
     */
    @PostMapping("/api/account/listBooks")
    SingleResponse<List<AcctInfoBookDto>> listBooks(@RequestBody QueryAcctInfoReq req, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 账簿划转记账
     * @param req
     * @param from
     * @return
     */
    @PostMapping("/api/account/transBook")
    SingleResponse transBook(@RequestBody TransAcctReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 营销池资金释放
     * @param req
     * @param from
     * @return
     */
    @PostMapping("/api/account/mktReleaseOrAppend")
    SingleResponse mktReleaseOrAppend(@RequestBody MktPoolReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 根据账户号查询账户
     * @param acctNo
     * @return
     */
    @PostMapping("/api/account/getByAcctNo")
    SingleResponse<AcctInfoMainDto> getByAcctNo(@RequestParam("acctNo") String acctNo,@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 新增账户信息
	 * @param acctInfoMainDto
	 * @return
	 */
	@PostMapping("/api/account/saveAcct")
	SingleResponse saveAcct(@RequestBody AcctInfoMainDto acctInfoMainDto,@RequestHeader(SecurityConstants.FROM) String from);

	/**
     * 修改账户信息
     * @param acctInfoMainDto
     * @return
     */
    @PostMapping("/api/account/updateAcct")
    SingleResponse updateAcct(@RequestBody AcctInfoMainDto acctInfoMainDto,@RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 删除账户
     * @param acctNo
     * @return
     */
    @PostMapping("/api/account/removeAcct")
    SingleResponse removeAcct(@RequestParam("acctNo") String acctNo,@RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 修改账薄信息
     * @param acctInfoBookDto
     * @return
     */
    @PostMapping("/api/account/updateAcctBook")
    SingleResponse updateAcctBook(@RequestBody AcctInfoBookDto acctInfoBookDto,@RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 删除账薄
     * @param acctNo
     * @return
     */
    @PostMapping("/api/account/removeAcctBook")
    SingleResponse removeAcctBook(@RequestParam("bookNo") String acctNo,@RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 根据账薄号查询账薄
     * @param bookNo
     * @return
     */
    @PostMapping("/api/account/getByBookNo")
    SingleResponse<AcctInfoBookDto> getByBookNo(@RequestParam("bookNo") String bookNo,@RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 统计商户在途账簿记账日内退款出金总额
     *
     * @param userId
     * @param userType
     * @param acctDate
     * @param from
     * @return
     */
    @RequestMapping("/api/account/count/out/pendAmt")
    SingleResponse<CollectionPo> countOutPendAmt(@RequestParam("userId") String userId, @RequestParam("userType") String userType, @RequestParam("galleryId") String galleryId, @RequestParam("acctDate") String acctDate, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 资金结算
     * @param settleBalanceReqDto
     * @return
     */
    @PostMapping("/api/account/trade/settle")
    SingleResponse tradeAcctSettle(@RequestBody SettleBalanceReqDto settleBalanceReqDto, @RequestHeader(SecurityConstants.FROM) String from);


    /**
     * 查询账户列表分页
     * @param req
     * @param from
     * @return
     */
//    @PostMapping("/api/account/pageAccts")
//    SingleResponse<Page<AcctInfoMainDto>> pageAccts(@RequestBody QueryAcctInfoReq req, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 电子账簿创建
     *
     * @param elecBookCreateReqDto
     * @return
     */
    @PostMapping("/api/account/book/create")
    SingleResponse createElecBook(@RequestBody ElecBookCreateReqDto elecBookCreateReqDto,@RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 查询账户列表
     * @param req
     * @param from
     * @return
     */
    @PostMapping("/api/account/findOneAcct")
    SingleResponse<AcctInfoMainDto> findOneAcct(@RequestBody QueryAcctInfoReq req, @RequestHeader(SecurityConstants.FROM) String from);

    /**
     * 查询账户账簿list
     * @param req
     * @param from
     * @return
     */
    @PostMapping("/api/account/listAcctBook")
    SingleResponse<Page<AcctBookInfoResp>> listAcctBook(@RequestBody AcctBooksDto req, @RequestHeader(SecurityConstants.FROM) String from);


    /**
     * 新增绑定账户信息
     * @param acctInfoMainDto
     * @param from
     * @return
     */
    @PostMapping("/api/account/bankAcctBindInfo")
    SingleResponse saveBankAcctBind(@RequestBody BankAcctBindInfoDto acctInfoMainDto, @RequestHeader(SecurityConstants.FROM) String from);

}
