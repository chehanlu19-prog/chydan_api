package com.kuye.chydan.service.order.feign;


import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.Page;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.common.core.util.R;
import com.kuye.chydan.common.core.util.Rresult;
import com.kuye.chydan.service.order.dto.*;
import com.kuye.chydan.service.order.dto.account.SettleBalanceReqDto;
import com.kuye.chydan.service.order.dto.common.ResultRespDto;
import com.kuye.chydan.service.order.dto.req.CollectionPoDto;
import com.kuye.chydan.service.order.dto.req.CustCancelDashboardInfoReq;
import com.kuye.chydan.service.order.dto.req.CustCleanDashboardInfoReq;
import com.kuye.chydan.service.order.dto.req.CustOperateLogReqDto;
import com.kuye.chydan.service.order.dto.req.CusumDashboardInfoReq;
import com.kuye.chydan.service.order.dto.req.FunderDashboardInfoReq;
import com.kuye.chydan.service.order.dto.req.GalleryCreateReqDto;
import com.kuye.chydan.service.order.dto.req.GalleryLogUpdateReqDto;
import com.kuye.chydan.service.order.dto.req.OrderLogSettleDto;
import com.kuye.chydan.service.order.dto.req.QueryCustWaitRepayMchInfoReq;
import com.kuye.chydan.service.order.dto.req.QueryMchDisReqDto;
import com.kuye.chydan.service.order.dto.req.SubscribeNotiyReqDto;
import com.kuye.chydan.service.order.dto.req.account.BookQueryReqDto;
import com.kuye.chydan.service.order.dto.req.calc.CalcuFeeReq;
import com.kuye.chydan.service.order.dto.req.calc.CalcuQueryReq;
import com.kuye.chydan.service.order.dto.req.contract.DownloadContractReqDto;
import com.kuye.chydan.service.order.dto.req.contract.QueryContractReqDto;
import com.kuye.chydan.service.order.dto.req.deposit.CancelNotifyReqDto;
import com.kuye.chydan.service.order.dto.req.deposit.DepositNotifyReqDto;
import com.kuye.chydan.service.order.dto.req.deposit.MchBuybackReq;
import com.kuye.chydan.service.order.dto.req.discount.PayDiscountReqDto;
import com.kuye.chydan.service.order.dto.req.discount.RepayDiscountReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.CreateOrderByMallReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.CreateOrderReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.FirstPayResultQueryReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.FullPayQueryReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.MerchantOrderCloseReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.OrderLinkCustomerReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.OrderPayCancelReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.PayingQueryOrderReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.QueryByAppReq;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.QueryOrderInfoReqDto;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.QueryPagingOrderReq;
import com.kuye.chydan.service.order.dto.req.refund.InvokeRefundManagerReqDto;
import com.kuye.chydan.service.order.dto.req.refund.InvokeRefundReqDto;
import com.kuye.chydan.service.order.dto.req.refund.QueryRefundReqDto;
import com.kuye.chydan.service.order.dto.req.repay.CreateRepayReq;
import com.kuye.chydan.service.order.dto.req.repay.QueryRepayResultReq;
import com.kuye.chydan.service.order.dto.resp.CustCancelDashboardInfoResp;
import com.kuye.chydan.service.order.dto.resp.CusumDashboardInfoResp;
import com.kuye.chydan.service.order.dto.resp.FirstPayResultQueryRes;
import com.kuye.chydan.service.order.dto.resp.FunderDashboardInfoResp;
import com.kuye.chydan.service.order.dto.resp.GalleryCreateRespDto;
import com.kuye.chydan.service.order.dto.resp.MchBuybackResp;
import com.kuye.chydan.service.order.dto.resp.QueryCustWaitRepayMchInfoResp;
import com.kuye.chydan.service.order.dto.resp.QueryMchDisRespDto;
import com.kuye.chydan.service.order.dto.resp.RepayMsgSendRespDto;
import com.kuye.chydan.service.order.dto.resp.SettleBalanceRespDto;
import com.kuye.chydan.service.order.dto.resp.account.BookQueryRespDto;
import com.kuye.chydan.service.order.dto.resp.calc.CalcCostRuleDto;
import com.kuye.chydan.service.order.dto.resp.calc.CalcuFeeRespDto;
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
	Rresult<QueryByAppRespDto> payQueryByAppInner(@RequestBody QueryByAppReq req, @RequestHeader(SecurityConstants.FROM) String from);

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
	 * 电子账簿查询
	 *
	 * @param bookQueryReqDto
	 * @return
	 */
	//TODO  小程序未調用
	@PostMapping("/elec/book/findElecBook")
	R<BookQueryRespDto> findElecBook(@RequestBody BookQueryReqDto bookQueryReqDto, @RequestHeader(SecurityConstants.FROM) String from);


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
	@PostMapping("/api/cust/clean/dashboard")
	SingleResponse<Set<String>> getCustCleanOrder(@RequestBody CustCleanDashboardInfoReq dto, @RequestHeader(SecurityConstants.FROM) String from);
	@PostMapping("/api/cust/cancel/dashboard")
	SingleResponse<List<CustCancelDashboardInfoResp>> getCustCancelOrder(@RequestBody CustCancelDashboardInfoReq dto, @RequestHeader(SecurityConstants.FROM) String from);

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


	/**
	 *
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/order/mall/pay")
	SingleResponse<String> createOrderByMall(@RequestBody CreateOrderByMallReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 商户查询支付结果
	 * @param var1
	 * @param var2
	 * @return
	 */
	@PostMapping({"/api/order/pay/queryByMch"})
	SingleResponse<QueryByAppRespDto> payQueryByMch(@RequestBody QueryByAppReq var1, @RequestHeader("from") String var2);

	/**
	 * 获取微信Urllink
	 */
	@PostMapping({"/wechat/linkUrl"})
	SingleResponse<String> getUrlLink(@RequestParam("path") String path, @RequestParam("query") String query,@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取支付宝Urllink
	 */
	@PostMapping({"/alipay/linkUrl"})
	SingleResponse<String> getAlipayUrlLink(@RequestParam("path") String path, @RequestParam("query") String query,@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 *
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping({"/api/order/merchant/close"})
	SingleResponse merchantOrderClose(@RequestBody MerchantOrderCloseReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询用户下单数
	 * @param dto ：customer 必填
	 * @param from
	 * @return
	 */
	@ApiOperation("只要存在支付成功的订单，就是老户。（包括全款付，以及额度不足走全款付的订单）")
	@PostMapping("/api/order/query/isChydanNewCust")
	SingleResponse<Integer> isChydanNewCust(@RequestBody QueryMchDisReqDto dto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 交易退款累计
	 * @param merchantId
	 * @param from
	 * @return
	 */
	@RequestMapping("/api/order/queryPendFund")
	SingleResponse<QueryPendFundDto> queryPendFund(@RequestParam("merchantId") String merchantId, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 订单取消支付
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping({"/api/order/callOff"})
	SingleResponse orderCallOff(@RequestBody OrderPayCancelReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 计费计算接口
	 *
	 * @param
	 * @return
	 */

	@PostMapping(value = "/calculate/fee")
	 Rresult<String> calculateFee(@RequestBody CalcuFeeReq calcuFeeReq, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 计费计算接口(批量)
	 *
	 * @param
	 * @return
	 */

	@PostMapping(value = "/calculate/feeBatch")
	Rresult<List<CalcuFeeRespDto>> calculateFeeBatch(@RequestBody List<CalcuFeeReq> calcuFeeReqs, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询所有计费信息
	 * @return
	 */
	@PostMapping("/calculate/query")
	 Rresult<CalcCostRuleDto> queryCalc(@RequestBody CalcuQueryReq req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 用户同步
	 * @param synCustomerDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/order/customer/syn")
	Rresult synCustomer(@RequestBody SynCustomerDto synCustomerDto, @RequestHeader(SecurityConstants.FROM) String from);

}
