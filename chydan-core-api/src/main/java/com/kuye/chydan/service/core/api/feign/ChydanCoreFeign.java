package com.kuye.chydan.service.core.api.feign;


import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.service.core.dto.req.*;
import com.kuye.chydan.service.core.dto.resp.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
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
@Component
public interface ChydanCoreFeign {

	@PostMapping(value = "/core/customer/login")
	R customerLogin(@RequestBody CustomerLoginDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/queryOrgInfoByCondition")
	R<CoreOrganInfo> queryOrgInfoByCondition(@RequestBody OrganInfoQueryDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/query/store")
	R<CoreStoreInfo> queryStaticStore(@RequestBody CoreStoreInfo coreStoreInfo, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/queryCustNameById")
	R<CustNameResultDto> queryCustNameById(@RequestBody CustNameQueryDto reqDto);

	@PostMapping(value = "/coreInnerInvoke/queryAcqRouteInfByMerchantId")
	R<CoreAcqRoute> queryAcqRouteInfByMerchantId(@RequestBody AcqRuleQueryDto reqDto);

	/**
	 * 计费计算接口
	 *
	 * @param calcuFeeReqDto
	 * @return
	 */
	//GalleryOrderManager
	@PostMapping(value = "/corecalculate/calcfee")
	R calclateFee(@RequestBody CalcuFeeReqDto calcuFeeReqDto);


	/**
	 * 根据机构id，类型 获取扩展表信息
	 *
	 * @param dto
	 * @return
	 */
	@PostMapping(value = "/coreorganexpandinfo/getOrganExpandParamByName")
	R<CoreOrganExpandInfoRes> getOrganExpandParamByName(@RequestBody OrganExpendInfoQueryReq dto, @RequestHeader(SecurityConstants.FROM) String from);


	@PostMapping(value = "/core/organ/key/conf/getOne")
	R<String> findOneKeyConf(@RequestParam("organType") String organType, @RequestParam("organId") String organId, @RequestParam("signType") String signType);

	@PostMapping(value = "/coreInnerInvoke/queryOrgInfoListByCondition")
	R<List<CoreOrganInfo>> queryOrgInfoListByCondition(@RequestBody OrganInfoQueryDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询支付方式名称
	 *
	 * @param
	 * @return
	 */
	@PostMapping(value = "/core/organ/pay/meth/name")
	R<String> queryPayMethName(@RequestBody PayMethQueryReqDto reqDto);


	/**
	 * 注册个人用户并申请证书
	 * 查询注册信息
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping(value = "/core/seal/customerSeal/query")
	R<CustEsealQueryRespDto> custEsealQuery(CustEsealQueryReqDto reqDto);

	/**
	 * 查询企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/core/seal/entSeal/query")
	R<EntEsealQueryRespDto> entEsealQuery(@RequestBody EntEsealQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);


	@PostMapping(value = "/coreInnerInvoke/queryCustomerInfByCondition")
	R<CoreCustomerInfReq> queryCustomerInfByConditionAddFromIn(@RequestBody CoreCustomerInfReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);


	/**
	 * 更新企业签章信息
	 *
	 * @return
	 */
	@PostMapping("/core/seal/entSeal/update")
	R updateEntEseal(@RequestBody AcctEsealEntInfoReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 更新用户签章信息
	 *
	 * @return
	 */
	@PostMapping("/core/seal/customerSeal/update")
	R updateCustomerEseal(@RequestBody CustEsealQueryReqDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

}
