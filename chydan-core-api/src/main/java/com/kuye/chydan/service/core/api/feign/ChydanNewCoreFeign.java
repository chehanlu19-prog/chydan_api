package com.kuye.chydan.service.core.api.feign;

import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.common.core.util.Rresult;
import com.kuye.chydan.service.core.dto.CustLoginLogDto;
import com.kuye.chydan.service.core.dto.MchIntentionCollectReq;
import com.kuye.chydan.service.core.dto.card.*;
import com.kuye.chydan.service.core.dto.card.CardLibraryBatchReqDto;
import com.kuye.chydan.service.core.dto.card.CardLibraryBatchRespDto;
import com.kuye.chydan.service.core.dto.card.CardQueryRespDto;
import com.kuye.chydan.service.core.dto.card.OrganCardBatchQueryReqDto;
import com.kuye.chydan.service.core.dto.card.OrganCardQueryRespDto;
import com.kuye.chydan.service.core.dto.customer.req.CustInfoQueryReqDto;
import com.kuye.chydan.service.core.dto.customer.req.CustOperationLogDto;
import com.kuye.chydan.service.core.dto.customer.req.CustQueryReqDto;
import com.kuye.chydan.service.core.dto.customer.resp.CustQueryRespDto;
import com.kuye.chydan.service.core.dto.organ.AcqGalleryRespDto;
import com.kuye.chydan.service.core.dto.organ.AcqRouteRespDto;
import com.kuye.chydan.service.core.dto.organ.FunderDetailsRespDto;
import com.kuye.chydan.service.core.dto.organ.MerchantDetailsRespDto;
import com.kuye.chydan.service.core.dto.organ.PlatDetailsRespDto;
import com.kuye.chydan.service.core.dto.organ.StoreDetailsRespDto;
import com.kuye.chydan.service.core.dto.partner.PartnerAddReq;
import com.kuye.chydan.service.core.dto.partner.PartnerQueryResp;
import com.kuye.chydan.service.core.dto.req.AcctEsealEntInfoDto;
import com.kuye.chydan.service.core.dto.req.CoreStoreInfoReqDto;
import com.kuye.chydan.service.core.dto.req.CustEsealQueryReqDto;
import com.kuye.chydan.service.core.dto.req.CustFirstOrderReq;
import com.kuye.chydan.service.core.dto.req.EntEsealQueryReqDto;
import com.kuye.chydan.service.core.dto.req.SignReqDto;
import com.kuye.chydan.service.core.dto.req.ValidateSignReqDto;
import com.kuye.chydan.service.core.dto.resp.CoreCustomerInfoResp;
import com.kuye.chydan.service.core.dto.resp.CoreStoreResultDto;
import com.kuye.chydan.service.core.dto.resp.CustEsealQueryRespDto;
import com.kuye.chydan.service.core.dto.resp.CustFirstOrderResp;
import com.kuye.chydan.service.core.dto.resp.EntEsealQueryRespDto;
import com.kuye.chydan.service.core.dto.resp.EnterpriseInfoResp;
import com.kuye.chydan.service.core.dto.resp.ProvinceResp;
import com.kuye.chydan.service.core.dto.wechat.ChydanUserResp;
import com.kuye.chydan.service.core.dto.wechat.WechatLoginDto;
import com.kuye.chydan.service.core.dto.wechat.WechatRegisterDto;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "chydan-core-biz", contextId = "chydan-core")
@Component
public interface ChydanNewCoreFeign {

    @PostMapping(value = "/newcore/customer/wxmini/login")
	Rresult<ChydanUserResp> wxLogin(@RequestBody WechatLoginDto wechatLoginDto, @RequestHeader(SecurityConstants.FROM) String from);

    @PostMapping(value = "/newcore/customer/wxmini/register")
    Rresult<ChydanUserResp> wxRegister(@RequestBody WechatRegisterDto wechatRegisterDto);

    @PostMapping(value = "/newcore/customer/saveLoginLog")
    Rresult saveCustLoginLog(@RequestBody CustLoginLogDto custLoginLogDto,@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 卡片信息查询
	 * @param cardId
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/card/get/info")
	Rresult<CardQueryRespDto> getCardInfo(@RequestBody Long cardId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取客户信息
	 * @param custQueryReqDto
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/customer/getCust")
	Rresult<CustQueryRespDto> getCust(@RequestBody CustQueryReqDto custQueryReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询客户是否为新客
	 * @param req
	 * @param from
	 * @return
	 */
	@ApiOperation(value = "查询客户是否为新客")
	@PostMapping(value = "/newcore/customer/custFirstOrder")
	Rresult<CustFirstOrderResp> custFirstOrder(@RequestBody CustFirstOrderReq req, @RequestHeader(SecurityConstants.FROM) String from);

	//批量查询卡片商品库名称
	@PostMapping(value = "/newcore/card/cardLibrary/batch")
	Rresult<CardLibraryBatchRespDto> getCardLibraryBatch(@RequestBody CardLibraryBatchReqDto reqDto);

	@PostMapping(value = "/newcore/customer/saveOperationLog")
	Rresult saveCustOperationLog(@RequestBody CustOperationLogDto custOperationLogDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 卡片信息查询
	 * @param cardId
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/card/queryList")
	Rresult<List<CardQueryRespDto>> getCardList(@RequestBody List<Long> cardId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 生成个人签章
	 *
	 * @return
	 */
	@PostMapping("/newcore/eseal/query")
	Rresult<CustEsealQueryRespDto> custEsealQuery(@RequestBody CustEsealQueryReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	//根据客户号查询客户身份证号归属地
	@PostMapping(value = "/newcore/area/query")
	Rresult<ProvinceResp> getArea(@RequestParam("customerId") String customerId);

	//批量查询客户信息
	@PostMapping(value = "/newcore/customer/info/batch")
	Rresult<List<CoreCustomerInfoResp>> getCustomerInfoBatch(@RequestBody List<String> customerIds,@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取客户信息:新用户的时候。
	 * @param custQueryReqDto
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/customer/getNewCust")
	Rresult<CustQueryRespDto> getNewCust(@RequestBody CustQueryReqDto custQueryReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 更新用户签章信息
	 *
	 * @return
	 */
	@PostMapping("/newcore/customerSeal/update")
	Rresult updateCustomerEseal(@RequestBody CustEsealQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取客户信息:根据客户手机号，客户名称，客户编号查询
	 * @param custQueryReqDto
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/customer/getCust/custInfo")
	Rresult<CustQueryRespDto> getCustInfo(@RequestBody CustInfoQueryReqDto custQueryReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取合作方列表信息
	 * @return
	 */
	@PostMapping(value = "/newcore/partner/list")
	Rresult<List<PartnerQueryResp>> getPartnerList(@RequestParam("partnerName")String partnerName,@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据合作方编号或者授权码编号获取合作方信息
	 * 两个参数不能同时为空
	 * @param partnerId
	 * @return
	 */
	@PostMapping(value = "/newcore/partner/get")
	Rresult<PartnerQueryResp> queryPartnerInfo(@RequestParam("partnerId")String partnerId ,
											   @RequestParam("partnerName")String partnerName,@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取平台信息
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/plat/get")
	Rresult<PlatDetailsRespDto> getPTDetail(@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据商户id查询商户信息
	 * @param merchantId
	 * @return
	 */
	@PostMapping(value = "/newcore/merchant/get")
	Rresult<MerchantDetailsRespDto> getMerchantDetail(@RequestParam("merchantId") String merchantId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据合作方编号查询商户信息
	 * @param partnerId
	 * @return
	 */
	@PostMapping(value = "/newcore/merchant/queryByPartnerId")
	Rresult<List<MerchantDetailsRespDto>> getMerchantList(@RequestParam("partnerId") String partnerId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取商户列表
	 * @return
	 */
	@PostMapping(value = "/newcore/merchant/list")
	Rresult<List<MerchantDetailsRespDto>> getMerchantList(@RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 根据资方id查询资方基本信息
	 * @param funderId
	 * @return
	 */
	@PostMapping(value = "/newcore/funder/get")
	Rresult<FunderDetailsRespDto> getFunderDetail(@RequestParam("funderId") String funderId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取资方基本信息列表
	 * @return
	 */
	@PostMapping(value = "/newcore/funder/list")
	Rresult<List<FunderDetailsRespDto>> getFunderList(@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据商户id获取路由信息
	 * @param merchantId
	 * @return
	 */
	@GetMapping(value = "/newcore/acq/route/get")
	Rresult<AcqRouteRespDto> getAcqRouteByMerchantId(@RequestParam("merchantId") String merchantId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据通道编号获取通道信息
	 * @param galleryId
	 * @return
	 */
	@GetMapping(value = "/newcore/acq/gallery/get")
	Rresult<AcqGalleryRespDto> getGalleryById(@RequestParam("galleryId") String galleryId, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 获取通道信息列表
	 * @param
	 * @return
	 */
	@GetMapping(value = "/newcore/acq/gallery/query")
	Rresult<List<AcqGalleryRespDto>> galleryQuery(@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据统一社会信用代码查询商户信息
	 * @param uscc
	 * @return
	 */
	@GetMapping(value = "/newcore/merchant/queryByUscc")
	Rresult<MerchantDetailsRespDto> queryByUscc(@RequestParam("uscc") String uscc, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 *获取机构密钥配置信息
	 * @param organType
	 * @param organId
	 * @param signType
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/organ/key/conf/getOne")
	Rresult<String> findOneKeyConf(@RequestParam("organType") String organType,
								   @RequestParam("organId") String organId,
								   @RequestParam("signType") String signType,
							 @RequestHeader(SecurityConstants.FROM) String from);


	//加签接口
	@PostMapping(value = "/newcore/organ/key/conf/sign")
	Rresult<String> apiSign(@RequestBody SignReqDto signReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	//验签接口
	@PostMapping(value = "/newcore/organ/key/conf/validate/sign")
	Rresult<String> apiValidateSign(@RequestBody ValidateSignReqDto validateSignReqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 新增合作方
	 * @param req PartnerAddReq
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/newcore/partner/save")
	Rresult partnerAdd(@RequestBody PartnerAddReq req, @RequestHeader(SecurityConstants.FROM) String from);

	//商城新增四次付门店
	@PostMapping(value = "/newcore/store/mall/add")
	Rresult mallAddStore(@RequestBody CoreStoreInfoReqDto coreStoreInfoReqDto);

	//根据商户号获取门店列表
	@GetMapping(value = "/newcore/store/selectDic")
	Rresult storeSelectDic(@RequestParam("merchantId") String merchantId,@RequestParam("partnerId") String partnerId);

	//根据商户号及门店编号查询门店详情
	@GetMapping(value = "/newcore/store/query/detail")
	Rresult<StoreDetailsRespDto> storeQueryDetail(@RequestParam("merchantId") String merchantId, @RequestParam("storeId") String storeId, @RequestHeader(SecurityConstants.FROM) String from);

	//根据商户号查询门店列表
	@GetMapping(value = "/newcore/store/query/list")
	Rresult<List<StoreDetailsRespDto>> getStoreListByMerchantId(@RequestParam("merchantId") String merchantId, @RequestHeader(SecurityConstants.FROM) String from);

	//根据门店id查询门店信息
	@GetMapping(value = "/newcore/store/query/id")
	Rresult<StoreDetailsRespDto> queryStoreById(@RequestParam("id") String id, @RequestHeader(SecurityConstants.FROM) String from);

	//批量获取机构卡片信息
	@PostMapping(value = "/newcore/card/batch")
	Rresult<OrganCardQueryRespDto> getOrganCardBatch(@RequestBody OrganCardBatchQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	//获取所有门店列表信息
	@GetMapping(value = "/newcore/store/all/list")
	Rresult<List<StoreDetailsRespDto>> getStoreList(@RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 商户入驻意向采集
	 */
	@PostMapping(value = "/newcore/mch/settle/intention/collect")
	Rresult mchIntentionCollect(@RequestBody MchIntentionCollectReq req);

	//门店收款码信息查询
	@PostMapping(value = "/newcore/store/staticCode/query")
	Rresult<CoreStoreResultDto> storeStaticCodeQuery(@RequestParam("codeId") String codeId);

	//根据统一社会信用代码查询企业信息
	@GetMapping(value = "/mall/getEnt/byUscc")
	SingleResponse<EnterpriseInfoResp> queryEntInfo(@RequestParam("uscc") String uscc, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/newcore/esealent/query")
	Rresult<EntEsealQueryRespDto> entEsealQuery(@RequestBody EntEsealQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 批量更新企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/newcore/esealent/update/batch")
	Rresult updateBatch(@RequestBody List<AcctEsealEntInfoDto> list, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 更新企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/newcore/esealent/update")
	Rresult updateEntEseal(@RequestBody AcctEsealEntInfoDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

}
