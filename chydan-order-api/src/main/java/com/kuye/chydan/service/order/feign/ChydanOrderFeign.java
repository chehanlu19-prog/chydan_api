package com.kuye.chydan.service.order.feign;


import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.common.core.constant.Page;
import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.order.dto.BankAcctBindInfoDto;
import com.kuye.chydan.service.order.dto.CrSubscribeRegInfoDto;
import com.kuye.chydan.service.order.dto.OrderLogFundDto;
import com.kuye.chydan.service.order.dto.WaitPayAmountDto;
import com.kuye.chydan.service.order.dto.account.SettleBalanceReqDto;
import com.kuye.chydan.service.order.dto.common.ResultRespDto;
import com.kuye.chydan.service.order.dto.req.BookBatchQueryReqDto;
import com.kuye.chydan.service.order.dto.req.CollectionPoDto;
import com.kuye.chydan.service.order.dto.req.CustCleanDashboardInfoReq;
import com.kuye.chydan.service.order.dto.req.CustOperateLogReqDto;
import com.kuye.chydan.service.order.dto.req.CusumDashboardInfoReq;
import com.kuye.chydan.service.order.dto.req.FunderDashboardInfoReq;
import com.kuye.chydan.service.order.dto.req.GalleryCreateReqDto;
import com.kuye.chydan.service.order.dto.req.GalleryLogUpdateReqDto;
import com.kuye.chydan.service.order.dto.req.OrderLogFund;
import com.kuye.chydan.service.order.dto.req.OrderLogSettleDto;
import com.kuye.chydan.service.order.dto.req.QueryCustWaitRepayMchInfoReq;
import com.kuye.chydan.service.order.dto.req.QueryMchDisReqDto;
import com.kuye.chydan.service.order.dto.req.SubscribeNotiyReqDto;
import com.kuye.chydan.service.order.dto.req.account.AcctInfoBookDto;
import com.kuye.chydan.service.order.dto.req.account.AcctInfoMainBookDto;
import com.kuye.chydan.service.order.dto.req.account.AcctInfoMainDto;
import com.kuye.chydan.service.order.dto.req.account.AmtSplitAcctReqDto;
import com.kuye.chydan.service.order.dto.req.account.BookQueryReqDto;
import com.kuye.chydan.service.order.dto.req.account.ElecAcctQueryReqDto;
import com.kuye.chydan.service.order.dto.req.account.ElecBookCreateReqDto;
import com.kuye.chydan.service.order.dto.req.account.ElecBookPo;
import com.kuye.chydan.service.order.dto.req.account.MktPoolReqDto;
import com.kuye.chydan.service.order.dto.req.account.TransElecDto;
import com.kuye.chydan.service.order.dto.req.contract.DownloadContractReqDto;
import com.kuye.chydan.service.order.dto.req.contract.QueryContractReqDto;
import com.kuye.chydan.service.order.dto.req.deposit.CancelNotifyReqDto;
import com.kuye.chydan.service.order.dto.req.deposit.DepositNotifyReqDto;
import com.kuye.chydan.service.order.dto.req.deposit.MchBuybackReq;
import com.kuye.chydan.service.order.dto.req.discount.PayDiscountReqDto;
import com.kuye.chydan.service.order.dto.req.discount.RepayDiscountReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.*;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.CreateOrderReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.FirstPayResultQueryReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.FullPayQueryReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.OrderLinkCustomerReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.PayingQueryOrderReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.QueryByAppReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.QueryOrderInfoReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.QueryPagingOrderReq;
import com.kuye.chydan.service.order.dto.req.refund.InvokeRefundManagerReqDto;
import com.kuye.chydan.service.order.dto.req.refund.InvokeRefundReqDto;
import com.kuye.chydan.service.order.dto.req.refund.QueryRefundReqDto;
import com.kuye.chydan.service.order.dto.req.repay.CreateRepayReq;
import com.kuye.chydan.service.order.dto.req.repay.QueryRepayResultReq;
import com.kuye.chydan.service.order.dto.resp.CusumDashboardInfoResp;
import com.kuye.chydan.service.order.dto.resp.FirstPayResultQueryRes;
import com.kuye.chydan.service.order.dto.resp.FunderDashboardCusumInfoResp;
import com.kuye.chydan.service.order.dto.resp.FunderDashboardInfoResp;
import com.kuye.chydan.service.order.dto.resp.GalleryCreateRespDto;
import com.kuye.chydan.service.order.dto.resp.MchBuybackResp;
import com.kuye.chydan.service.order.dto.resp.QueryCustWaitRepayMchInfoResp;
import com.kuye.chydan.service.order.dto.resp.QueryMchDisRespDto;
import com.kuye.chydan.service.order.dto.resp.RepayMsgSendRespDto;
import com.kuye.chydan.service.order.dto.resp.SettleBalanceRespDto;
import com.kuye.chydan.service.order.dto.resp.account.AmtSplitAcctRespDto;
import com.kuye.chydan.service.order.dto.resp.account.BookQueryRespDto;
import com.kuye.chydan.service.order.dto.resp.contract.DownloadContractRespDto;
import com.kuye.chydan.service.order.dto.resp.contract.QueryContractRespDto;
import com.kuye.chydan.service.order.dto.resp.discount.PayDiscountRes;
import com.kuye.chydan.service.order.dto.resp.orderbizinfo.FullPayQueryRespDto;
import com.kuye.chydan.service.order.dto.resp.orderbizinfo.OrderInfoListRespDto;
import com.kuye.chydan.service.order.dto.resp.orderbizinfo.OrderInfoRes;
import com.kuye.chydan.service.order.dto.resp.orderbizinfo.QueryByAppRespDto;
import com.kuye.chydan.service.order.dto.resp.orderbizinfo.QueryOrderInfoResDto;
import com.kuye.chydan.service.order.dto.resp.refund.InvokeRefundRespDto;
import com.kuye.chydan.service.order.dto.resp.refund.QueryRefundRespDto;
import com.kuye.chydan.service.order.dto.resp.repay.CreateOverdueRepayRespDto;
import com.kuye.chydan.service.order.dto.resp.repay.CreateRepayRespDto;
import com.kuye.chydan.service.order.dto.resp.repay.QueryRepayRes;
import com.kuye.chydan.service.order.dto.resp.repay.QueryRepayResultRes;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;


/**
 * @author li.xiang
 * @program: woopay
 * @description: 订单feign服务
 * @date 2021-11-29 10:56:45
 * @Version 1.0
 */
@Component
@FeignClient(value = "chydan-order-biz", contextId = "chydan-order-1")
public interface ChydanOrderFeign {

	/**
	 * 首款支付结果查询
	 * @param req
	 * @return
	 */
	@PostMapping("/api/order/firstpay/result/query")
	SingleResponse<FirstPayResultQueryRes> firstPayResultQuery(@RequestBody FirstPayResultQueryReq req);

	/**
	 * 首款营销调整
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/api/order/pay/discount")
	SingleResponse<PayDiscountRes> payDiscount(@RequestBody PayDiscountReqDto reqDto);

	/**
	 * 尾款营销调整
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/api/order/repayment/discount")
	SingleResponse<PayDiscountRes> repayDiscount(@RequestBody RepayDiscountReqDto reqDto);

	/**
	 * 尾款支付结果查询
	 * @param req
	 * @return
	 */
	@PostMapping("/api/order/repayment/result/query")
	SingleResponse<QueryRepayResultRes> repayResultQuery(@RequestBody QueryRepayResultReq req);

	/**
	 * 尾款订单查询
	 * @param req
	 * @return
	 */
	@PostMapping("/api/order/repayment/query")
	SingleResponse<QueryRepayRes> repaymentQuery(@RequestBody QueryRepayResultReq req);

	@PostMapping("/api/order/pay/create")
	SingleResponse<OrderInfoRes> createOrder(@RequestBody CreateOrderReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/setCusotmer")
	SingleResponse customerOrder(@RequestBody OrderLinkCustomerReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/pay/paging/query")
	R QuerypayListByApp(@RequestBody QueryPagingOrderReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/pay/queryByApp")
	R queryDetailByApp(@RequestBody QueryByAppReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 用户订单列表查询
	 *
	 * @param req
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/api/order/customer/list")
	SingleResponse<List<OrderInfoListRespDto>> customerOrderList(@RequestBody PayingQueryOrderReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 支付订单查询—小程序
	 *
	 * @param req
	 * @return
	 */
	@PostMapping(value = "/api/order/pay/queryByApp/inner")
	SingleResponse<QueryByAppRespDto> payQueryByApp(@RequestBody QueryByAppReq req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 记录充值提现流水
	 *
	 * @param orderLogFund
	 * @return
	 */
	// TODO: 2022/8/22  这个controller 在order里面没有写，实现
	@PostMapping(value = "/orderlogfund/recharge/save")
	R<Boolean> saveOrderLogFund(@RequestBody OrderLogFundDto orderLogFund);

	//TODO
	@PostMapping(value = "/trans/acctinfoelecbook/pageInfoBook")
	R<List<AcctInfoMainBookDto>> pageInfoBook(@RequestParam("acctNo") String acctNo);

	/**
	 * 申请/追加营销池资金
	 *
	 * @param mktPoolReqDto
	 * @return
	 */
	//TODO
	@PostMapping("/elec/book/applyAndAppendElecBook")
	R applyAndAppendElecBook(@RequestBody MktPoolReqDto mktPoolReqDto);

	/**
	 * 释放营销资金
	 *
	 * @param mktPoolReqDto
	 * @return
	 */
	//TODO
	@PostMapping("/elec/book/releaseElecBook")
	R releaseElecBook(@RequestBody MktPoolReqDto mktPoolReqDto);

	/**
	 * 账簿内资金划转
	 *
	 * @param transElecDto
	 * @return
	 */
	//TODO
	@PostMapping("/elec/book/transElecBook")
	R transElecBook(@RequestBody TransElecDto transElecDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 电子账簿查询
	 *
	 * @param acctNo
	 * @param bookType
	 * @return
	 */
	//TODO
	@PostMapping("/elec/book/findOneBook")
	R<ElecBookPo> findOneBook(@RequestParam("acctNo") String acctNo, @RequestParam("bookType") String bookType, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 电子账簿查询
	 *
	 * @param bookNo
	 * @return
	 */
	//TODO
	@PostMapping("/elec/book/query/bookNo")
	R queryElecBook(@RequestParam("bookNo") String bookNo);


	/**
	 * 电子账簿创建
	 *
	 * @param elecBookCreateReqDto
	 * @return
	 */
	//TODO
	@PostMapping("/elec/book/create")
	R createElecBook(@RequestBody ElecBookCreateReqDto elecBookCreateReqDto);

	/**
	 * 电子账户查询
	 */
	//TODO
	@PostMapping("/elec/acct/query")
	R queryElecAcct(@RequestBody ElecAcctQueryReqDto elecAcctQueryReqDto);

	/**
	 * 电子账簿查询
	 *
	 * @param bookQueryReqDto
	 * @return
	 */
	//TODO
	@PostMapping("/elec/book/findElecBook")
	R<BookQueryRespDto> findElecBook(@RequestBody BookQueryReqDto bookQueryReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 通过acctNo查询
	 *
	 * @param acctNo
	 * @return
	 */
	//TODO
	@PostMapping("/trans/acctinfomain/getByAcctNo")
	R<AcctInfoMainDto> getByAcctNo(@RequestParam("acctNo") String acctNo);


	/**
	 * 账户分页查询
	 */
	//TODO  return的page 需要转换一下，mybatis自带的page没有
	@PostMapping("/trans/acctinfomain/pageInfo")
	R<Page<AcctInfoMainBookDto>> pageAcctInfo(@RequestParam("size") long size,
											  @RequestParam("total") long total,
											  @RequestParam("current") long current,
											  @RequestBody AcctInfoMainBookDto acctInfoMain);


	/**
	 * 电子账户查询
	 */
	//TODO
	@RequestMapping("/trans/acctinfomain/findOneAcct")
	R<AcctInfoMainDto> findOneAcct(@RequestParam("blngSrcId") String blngSrcId, @RequestParam("blngSrcTp") String blngSrcTp, @RequestParam("galleryId") String galleryId, @RequestParam("outUserId") String outUserId);

	/**
	 * 电子账户新增
	 */
	//TODO
	@PostMapping("/trans/acctinfomain/saveAcct")
	R<AcctInfoMainDto> saveAcct(@RequestBody AcctInfoMainDto acctInfoMain);

	/**
	 * 电子账户修改
	 */
	//TODO
	@PostMapping("/trans/acctinfomain/updateAcct")
	R updateAcct(@RequestBody AcctInfoMainDto acctInfoMain);

	/**
	 * 电子账户删除
	 *
	 * @param acctNo
	 * @return
	 */
	//TODO
	@PostMapping("/trans/acctinfomain/removeAcct")
	R removeAcct(@RequestParam("acctNo") String acctNo);


	/**
	 * 电子账簿查询(list)
	 *
	 * @param acctNo
	 * @return
	 */
	//TODO
	@PostMapping("/trans/acctinfoelecbook/listBooks")
	R<List<AcctInfoBookDto>> listBooks(@RequestParam("acctNo") String acctNo, @RequestParam("bookType") String bookType);

	/**
	 * 电子账户删除
	 *
	 * @param bookNo
	 * @return
	 */
	//TODO
	@DeleteMapping("/trans/acctinfoelecbook/{bookNo}")
	R removeAcctBook(@PathVariable(value = "bookNo") String bookNo);

	/**
	 * 创建订单支付通道流水表
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/ord/gallery/create")
	R<GalleryCreateRespDto> galleryCreate(@RequestBody GalleryCreateReqDto reqDto);

	/**
	 * 更新订单支付通道流水表
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/ord/gallery/update")
	R galleryLogUpdate(@RequestBody GalleryLogUpdateReqDto reqDto);

	@PostMapping("/bankacctbindinfo/queryById")
	R<BankAcctBindInfoDto> queryById(@RequestParam("bindLogId") String bindLogId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 分账交易
	 *
	 * @param amtSplitAcctReqDto
	 * @return
	 */
	//TODO 临时使用，后期删除
	@PostMapping("/acct/trade/split")
	R<AmtSplitAcctRespDto> tradeAcctSplit(@RequestBody AmtSplitAcctReqDto amtSplitAcctReqDto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 根据外部订单号查询充值订单
	 *
	 * @param outOrderId
	 * @return
	 */
	//TODO 临时使用，后期删除
	@RequestMapping(value = "/orderlogfund/recharge/query")
	R<OrderLogFundDto> queryRecharge(@RequestParam("outOrderId") String outOrderId);

	/**
	 * 新增客户操作流水日志
	 *
	 * @return
	 */
	@PostMapping("/credit/risk/customer/operate")
	R custOperate(@RequestBody CustOperateLogReqDto req);

	/**
	 * 查询订阅通知
	 */
	@PostMapping("/cr/subscribe/query")
	R<List<CrSubscribeRegInfoDto>> subscribeQuery(@RequestBody CrSubscribeRegInfoDto reqDto);

	/**
	 * 订阅通知
	 */
	@PostMapping("/api/order/subscribe")
	SingleResponse subscribe(@RequestBody SubscribeNotiyReqDto reqDto);

	/**
	 * 资金结算
	 *
	 * @param settleBalanceReqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/acct/trade/settle")
	R<SettleBalanceRespDto> tradeAcctSettle(@RequestBody SettleBalanceReqDto settleBalanceReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@RequestMapping(value = "/ord/recon/actualRecon")
	R<Boolean> actualRecon(@RequestParam("reconDate") String reconDate, @RequestHeader(SecurityConstants.FROM) String from);

	@RequestMapping(value = "/orderlogsettle/findOne")
	R<OrderLogSettleDto> findOneRecon(@RequestParam("organId") String organId, @RequestParam("billDate") String billDate, @RequestHeader(SecurityConstants.FROM) String from);

	@RequestMapping(value = "/orderlogsettle/calc/inAmt")
	R<CollectionPoDto> calcInAmt(@RequestParam("organId") String organId, @RequestParam("billDate") String billDate, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/orderlogsettle/recordSettleLog")
	R<Boolean> recordSettleLog(@RequestBody OrderLogSettleDto orderLogSettle, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/orderlogsettle/updateSettleLog")
	R<Boolean> updateSettleLog(OrderLogSettleDto orderLogSettle, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 统计商户在途账簿记账日内退款出金总额
	 *
	 * @param blngSrcId
	 * @param blngSrcTp
	 * @param acctDate
	 * @param from
	 * @return
	 */
	@RequestMapping("/acctlogtrade/count/out/pendAmt")
	R<CollectionPoDto> countOutPendAmt(@RequestParam("blngSrcId") String blngSrcId, @RequestParam("blngSrcTp") String blngSrcTp, @RequestParam("galleryId") String galleryId, @RequestParam("acctDate") String acctDate, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 查询订单信息
	 *
	 * @param dto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/order/query")
	R<QueryOrderInfoResDto> queryOrderById(@RequestBody QueryOrderInfoReqDto dto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 创建尾单
	 *
	 * @param dto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/order/repay/createRepay")
	SingleResponse<CreateRepayRespDto> createRepay(@RequestBody CreateRepayReq dto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 创建尾单
	 *
	 * @param dto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/order/repay/createOverdueRepay")
	SingleResponse<CreateOverdueRepayRespDto> createOverdueRepay(@RequestBody CreateRepayReq dto, @RequestHeader(SecurityConstants.FROM) String from);


	@ApiOperation(value = "全额支付结果查询—小程序", notes = "全额支付结果查询—小程序")
	@PostMapping(value = "/api/fullPay/res/query")
	SingleResponse<FullPayQueryRespDto> fullPayQueryRes(@RequestBody FullPayQueryReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	@ApiOperation(value = "用户合同列表查询—小程序", notes = "用户合同列表查询—小程序")
	@PostMapping(value = "/api/contract/queryPageByUser")
	SingleResponse<Page<QueryContractRespDto>> queryPageByCustomer(@RequestBody QueryContractReqDto dto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 订单申请退款
	 * @param dto
	 * @return
	 */
	@PostMapping("/api/order/invoke/refund")
	SingleResponse<InvokeRefundRespDto> invokeRefund(@RequestBody InvokeRefundReqDto dto);

	/**
	 * 订单申请退款（管理端）
	 * @param dto
	 * @return
	 */
	@PostMapping("/api/order/invoke/refund")
	@ApiOperation(value = "订单申请退款（管理端）", notes = "订单申请退款（管理端）")
	SingleResponse<InvokeRefundRespDto> invokeRefundManager(@RequestBody InvokeRefundManagerReqDto dto);

	/**
	 * 退款订单查询
	 * @param dto
	 * @return
	 */
	@PostMapping("/api/order/refund/query/merchant")
	SingleResponse<QueryRefundRespDto> queryRefundInfo(@RequestBody QueryRefundReqDto dto);

	@ApiOperation(value = "用户合同下载—小程序", notes = "用户合同列表下载—小程序")
	@PostMapping(value = "/api/contract/download/user")
	SingleResponse<DownloadContractRespDto> downloadByContract(@RequestBody DownloadContractReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据客户待还款订单查询商户信息
	 */
	@PostMapping("/api/order/cust/waitrepay/mch/query")
	SingleResponse<QueryCustWaitRepayMchInfoResp> queryCustWaitRepayMchInfo(@RequestBody QueryCustWaitRepayMchInfoReq dto);

	/**
	 * 查询还款消息发送条数
	 */
	@PostMapping("api/order/msgCount/send")
	SingleResponse<RepayMsgSendRespDto> repayMsgSend(@RequestHeader(SecurityConstants.FROM) String from);

	// TODO: 2022/9/7 解决exchange报错加的,没有实现
	@PostMapping(value = "/orderlogfund/recharge/save")
	R<Boolean> saveOrderLogFund(@RequestBody OrderLogFund orderLogFund);

	// TODO: 2022/9/7 解决exchange报错加的,没有实现
	@PostMapping(value = "/orderlogfund/recharge/update")
	R<Boolean> updateOrderLogFund(@RequestBody OrderLogFund orderLogFund);

	// TODO: 2022/9/7 解决exchange报错加的,没有实现
	@PostMapping(value = "/orderlogfund/withdraw/save")
	R<Boolean> saveWithdraw(@RequestBody OrderLogFund orderLogFund);

	// TODO: 2022/9/7 解决exchange报错加的,没有实现
	@PostMapping(value = "/orderlogfund/withdraw/update")
	R<Boolean> updateWithdraw(@RequestBody OrderLogFund orderLogFund);

	/**
	 * 电子账簿批量查询接口
	 *
	 * @param bookBatchQueryReqDto
	 * @return
	 */
	// TODO: 2022/9/7 解决exchange报错加的,没有实现
	@PostMapping("/elec/book/query/batch")
	R batchQueryElecBook(@RequestBody BookBatchQueryReqDto bookBatchQueryReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@RequestMapping(value = "/orderlogfund/withdraw/query")
	// TODO: 2022/9/7 解决exchange报错加的,没有实现
	R<OrderLogFund> queryWithdraw(@RequestParam("outOrderId") String outOrderId);

	/**
	 * 获取待还款总金额，最近一次待还款金额
	 */
	@PostMapping("/api/order/cust/waitrepay/getWaitPayAmount")
	SingleResponse<WaitPayAmountDto> getWaitPayAmount(@RequestBody QueryCustWaitRepayMchInfoReq dto,@RequestHeader(SecurityConstants.FROM) String from);

	@ApiOperation(value = "资方保证金通知", notes = "资方保证金通知")
	@PostMapping(value = "/api/deposit/notify/inner")
	SingleResponse<ResultRespDto> depositChangeNotify(@RequestBody DepositNotifyReqDto reqDto,@RequestHeader(SecurityConstants.FROM) String from);


	@ApiOperation(value = "保证金-资方收买撤销通知", notes = "保证金-资方收买撤销通知")
	@PostMapping(value = "/api/deposit/funder/deposit/cancel/notify/inner")
	SingleResponse<ResultRespDto> depositCancelNotify(@RequestBody CancelNotifyReqDto reqDto,
										 @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/deposit/mch/buyback")
	SingleResponse<MchBuybackResp> getMchBuyback(@RequestBody MchBuybackReq dto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/funder/dashboard")
	SingleResponse<FunderDashboardInfoResp> getFunderDashboardInfo(@RequestBody FunderDashboardInfoReq dto, @RequestHeader(SecurityConstants.FROM) String from);
	@PostMapping("/api/funder/cusum/dashboard")
	SingleResponse<FunderDashboardCusumInfoResp> getFunderDashboardCusumInfo(@RequestBody FunderDashboardInfoReq dto, @RequestHeader(SecurityConstants.FROM) String from);
	@PostMapping("/api/cust/clean/dashboard")
	SingleResponse<Set<String>> getCustCleanOrder(@RequestBody CustCleanDashboardInfoReq dto, @RequestHeader(SecurityConstants.FROM) String from);
	@PostMapping("/api/new/cust/pay")
	SingleResponse<Integer> getNewCustPay(@RequestParam("queryDate") String queryDate, @RequestHeader(SecurityConstants.FROM) String from);
	@PostMapping("/api/cusum/trx")
	SingleResponse<CusumDashboardInfoResp> cusumTrxDetail(@RequestBody CusumDashboardInfoReq req, @RequestHeader(SecurityConstants.FROM) String from);
	/**
	 * 订单转全额付
	 * @param orderId
	 * @param from
	 * @return
	 */
	@PostMapping("/api/order/change/fullpay")
	SingleResponse changeToFullPay(@RequestParam("orderId") String  orderId,@RequestParam("fullPayReason") String fullPayReason, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping("/api/order/query/mch/discount")
	SingleResponse<List<QueryMchDisRespDto>> queryMchDiscount(@RequestBody QueryMchDisReqDto dto,@RequestHeader(SecurityConstants.FROM) String from);

	}

	/**
	 *
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/order/mall/pay")
	SingleResponse<JSONObject> createOrderByMall(@RequestBody CreateOrderByMallReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);



}
