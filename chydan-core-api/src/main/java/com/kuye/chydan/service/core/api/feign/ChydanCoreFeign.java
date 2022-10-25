package com.kuye.chydan.service.core.api.feign;


import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.ApiRespContentDto;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.core.dto.req.AcctEsealEntInfoDto;
import com.kuye.chydan.service.core.dto.req.AcqRuleQueryDto;
import com.kuye.chydan.service.core.dto.req.AppliedMchInfoReqDto;
import com.kuye.chydan.service.core.dto.req.CalcuFeeReqDto;
import com.kuye.chydan.service.core.dto.req.CodeStoreDto;
import com.kuye.chydan.service.core.dto.req.CoreAcqRouteReqDto;
import com.kuye.chydan.service.core.dto.req.CoreCustomerInfReqDto;
import com.kuye.chydan.service.core.dto.req.CoreOrganQueryDto;
import com.kuye.chydan.service.core.dto.req.CoreStoreInfoReqDto;
import com.kuye.chydan.service.core.dto.req.CreditQuotaQueryReqDto;
import com.kuye.chydan.service.core.dto.req.CustEsealQueryReqDto;
import com.kuye.chydan.service.core.dto.req.CustNameQueryDto;
import com.kuye.chydan.service.core.dto.req.CustomerLoginDto;
import com.kuye.chydan.service.core.dto.req.CustomerPhoneUpdDto;
import com.kuye.chydan.service.core.dto.req.EntEsealQueryReqDto;
import com.kuye.chydan.service.core.dto.req.InnerPayMethInfoQueryDto;
import com.kuye.chydan.service.core.dto.req.OrgNameQueryDto;
import com.kuye.chydan.service.core.dto.req.OrganExpendInfoQueryDto;
import com.kuye.chydan.service.core.dto.req.OrganInfoQueryDto;
import com.kuye.chydan.service.core.dto.req.PayMethQueryDto;
import com.kuye.chydan.service.core.dto.req.PayMethQueryReqDto;
import com.kuye.chydan.service.core.dto.req.QueryFunderReqDto;
import com.kuye.chydan.service.core.dto.req.QueryStoreListDto;
import com.kuye.chydan.service.core.dto.req.SysFileReqDto;
import com.kuye.chydan.service.core.dto.resp.AcctInfoRespDto;
import com.kuye.chydan.service.core.dto.resp.AppliedMchInfoRespDto;
import com.kuye.chydan.service.core.dto.resp.CoreAcqGalleryInfoResDto;
import com.kuye.chydan.service.core.dto.resp.CoreAcqRouteResDto;
import com.kuye.chydan.service.core.dto.resp.CoreOrganExpandInfoDto;
import com.kuye.chydan.service.core.dto.resp.CoreOrganInfoResDto;
import com.kuye.chydan.service.core.dto.resp.CoreOrganResultDto;
import com.kuye.chydan.service.core.dto.resp.CorePayMethInfoRes;
import com.kuye.chydan.service.core.dto.resp.CoreStoreResultDto;
import com.kuye.chydan.service.core.dto.resp.CreditQuotaQueryRespDto;
import com.kuye.chydan.service.core.dto.resp.CustEsealQueryRespDto;
import com.kuye.chydan.service.core.dto.resp.CustNameResultDto;
import com.kuye.chydan.service.core.dto.resp.EntEsealQueryRespDto;
import com.kuye.chydan.service.core.dto.resp.MchStoreInfo;
import com.kuye.chydan.service.core.dto.resp.PayMethResultDto;
import com.kuye.chydan.service.core.dto.resp.QueryStoreByMerchantRespDto;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @description: 核心feign
 * @author: jiaB.Jin
 * @create: 2021-11-24 16:09
 **/
@FeignClient(name = "woopay-core-biz", contextId = "chydan-core-1")
public interface ChydanCoreFeign {

	@PostMapping(value = "/core/plat/info/get")
	R getPTDetail(@RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/core/organ/key/conf/getOne")
	R<String> findOneKeyConf(@RequestParam("organType") String organType, @RequestParam("organId") String organId, @RequestParam("signType") String signType);

	@PostMapping(value = "/coreInnerInvoke/queryCustNameById")
	R<CustNameResultDto> queryCustNameById(@RequestBody CustNameQueryDto reqDto);

	@PostMapping(value = "/coreInnerInvoke/queryOrgNameById")
	R queryOrgNameById(@RequestBody OrgNameQueryDto reqDto);

	@PostMapping(value = "/coreInnerInvoke/queryOrgInfoByCondition")
	R<CoreOrganInfoResDto> queryOrgInfoByCondition(@RequestBody OrganInfoQueryDto reqDto);

	@PostMapping(value = "/coreInnerInvoke/queryAcqRouteInfByMerchantId")
	R<CoreAcqRouteReqDto> queryAcqRouteInfByMerchantId(@RequestBody AcqRuleQueryDto reqDto);

	@PostMapping(value = "/coreInnerInvoke/queryPayMethInfoByConditon")
	R<List<CorePayMethInfoRes>> queryPayMethodsByCondition(@RequestBody InnerPayMethInfoQueryDto reqDto);

	@PostMapping(value = "/core/organ/query/list")
	R<List<CoreOrganInfoResDto>> queryCoreOrganInfos(@RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/queryOrgInfoListByCondition")
	R<List<CoreOrganInfoResDto>> queryOrgInfoListByCondition(@RequestHeader(SecurityConstants.FROM) String from, @RequestBody OrganInfoQueryDto reqDto);

	/**
	 * 查询客户信息
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping(value = "/coreInnerInvoke/queryCustomerInfByCondition")
	R<CoreCustomerInfReqDto> queryCustomerInfByCondition(@RequestBody CoreCustomerInfReqDto reqDto);

	@PostMapping(value = "/coreInnerInvoke/queryCustomerInfByCondition")
	R<CoreCustomerInfReqDto> queryCustomerInfByConditionAddFromIn(@RequestBody CoreCustomerInfReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 根据静态码查询门店信息
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping(value = "/coreInnerInvoke/queryStoreByCode")
	R<CoreStoreResultDto> queryStoreByCode(@RequestBody CodeStoreDto reqDto);

	@PostMapping(value = "/coreInnerInvoke/pay/meth/inner")
	R<PayMethResultDto> queryPayMethodsInner(@RequestBody PayMethQueryDto apiReqDto);

	@PostMapping(value = "/coreInnerInvoke/query/store")
	R<CoreStoreInfoReqDto> queryStaticStore(@RequestBody CoreStoreInfoReqDto coreStoreInfo, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询通道信息
	 *
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/coreInnerInvoke/queryAcqRouteInfo")
	R<CoreAcqRouteResDto> queryAcqRouteInfo(@RequestBody AcqRuleQueryDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询通道信息
	 *
	 * @param from
	 * @return
	 */
	@PostMapping(value = "/core/query/gallery/infos")
	R<List<CoreAcqGalleryInfoResDto>> queryGalleryInfos(@RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 获取机构信息
	 *
	 * @param
	 * @return
	 */
	@PostMapping(value = "/coreInnerInvoke/query/organInfo")
	R<CoreOrganResultDto> queryOrganInfo(@RequestBody CoreOrganQueryDto queryDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 更新客户信息表
	 */
	@PostMapping(value = "/core/customer/update")
	R updateCustomerInfo(@RequestBody CoreCustomerInfReqDto customerInf, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 修改手机号-1108
	 */
	@PostMapping(value = "/core/customer/phone/update")
	R<ApiRespContentDto> customerPhoneUpdate(@RequestBody CustomerPhoneUpdDto customerPhoneUpdDto);

	/**
	 * 根据机构id，类型 获取扩展表信息
	 *
	 * @param dto
	 * @return
	 */
	@PostMapping(value = "/coreorganexpandinfo/getOrganExpandParamByName")
	R<CoreOrganExpandInfoDto> getOrganExpandParamByName(@RequestBody OrganExpendInfoQueryDto dto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/core/customer/login")
	R customerLogin(@RequestBody CustomerLoginDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/acctesealentinfo/query")
	R<EntEsealQueryRespDto> entEsealQuery(@RequestBody EntEsealQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 批量更新企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/acctesealentinfo/update/batch")
	R updateBatch(@RequestBody List<AcctEsealEntInfoDto> list, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 更新企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/acctesealentinfo/update")
	R updateEntEseal(@RequestBody AcctEsealEntInfoDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 用户授信信息查询
	 *
	 * @return
	 */
	@PostMapping("/core/user/quota/query")
	SingleResponse<CreditQuotaQueryRespDto> userCreditQuotaQuery(@RequestBody CreditQuotaQueryReqDto req);

	/**
	 * 生成个人签章
	 *
	 * @return
	 */
	@PostMapping("/core/eseal/query")
	R<CustEsealQueryRespDto> custEsealQuery(@RequestBody CustEsealQueryReqDto req, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 下载个人签章
	 *
	 * @return
	 */
	@PostMapping("/core/eseal/download")
	R custEsealDownload(@RequestBody CustEsealQueryReqDto req);


	/**
	 * 计费计算接口
	 *
	 * @param calcuFeeReqDto
	 * @return
	 */
	//GalleryOrderManager
	@PostMapping(value = "/corecalculate/calcfee")
	R calclateFee(@RequestBody CalcuFeeReqDto calcuFeeReqDto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 通过系统编号和用户编号查询黑名单信息
	 *
	 * @param bizSysId
	 * @param bizUsrId
	 * @return
	 */
	//exchange模块的LogAspect，但是该方法没有对应controller
	@GetMapping("/bizblacklist/selectBlacklistByBizSysIdAndBizUsrId")
	R selectBlacklistByBizSysIdAndBizUsrId(@RequestParam("bizSysId") String bizSysId, @RequestParam("bizUsrId") String bizUsrId);

	/**
	 * 记录文件上传
	 *
	 * @param sysFile
	 * @return
	 */
	//credit模块IntoManager引入了该方法，但是并未真正使用，而且该方法没有对应的controller方法，没有真正实现
	@PostMapping("/sysfileinfo")
	R filerecordSave(@RequestBody SysFileReqDto sysFile);

	/**
	 * 查询支付方式名称
	 *
	 * @param
	 * @return
	 */
	@PostMapping(value = "/core/organ/pay/meth/name")
	R<String> queryPayMethName(@RequestBody PayMethQueryReqDto reqDto);

	/**
	 * 更新用户签章信息
	 *
	 * @return
	 */
	@PostMapping("/core/seal/customerSeal/update")
	R updateCustomerEseal(@RequestBody CustEsealQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 更新用户签章信息
	 *
	 * @return
	 */
	@PostMapping("/core/funder/acct/query")
	AcctInfoRespDto queryFunderAcct(@RequestBody QueryFunderReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 查询已签约商户信息
	 * @return
	 */
	@PostMapping("/coreInnerInvoke/apply/mch")
	R<List<AppliedMchInfoRespDto>> queryAppliedMchInfo(@RequestBody AppliedMchInfoReqDto reqDto,@RequestHeader(SecurityConstants.FROM) String from);

	@ApiOperation(value = "内部接口-查询商家下的门店列表信息")
	@PostMapping(value = "/coreInnerInvoke/query/StoreList")
	R<List<MchStoreInfo>> queryStoreList(@RequestBody OrganInfoQueryDto req, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/get/storeList")
	R<List<QueryStoreByMerchantRespDto>> storeList(@RequestBody QueryStoreListDto dto, @RequestHeader(SecurityConstants.FROM) String from);
}
