package com.kuye.chydan.service.core.api.feign;


import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.util.R;
import com.kuye.chydan.service.core.dto.req.CoreStoreInfo;
import com.kuye.chydan.service.core.dto.req.CustNameQueryDto;
import com.kuye.chydan.service.core.dto.req.CustomerLoginDto;
import com.kuye.chydan.service.core.dto.req.OrganInfoQueryDto;
import com.kuye.chydan.service.core.dto.resp.CoreOrganInfo;
import com.kuye.chydan.service.core.dto.resp.CustNameResultDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


/**
 * @description: 核心feign
 * @author: jiaB.Jin
 * @create: 2021-11-24 16:09
 **/
@FeignClient(name = "woopay-core-biz", contextId = "1")
@Component
public interface CoreFeign {

	@PostMapping(value = "/core/customer/login")
	R customerLogin(@RequestBody CustomerLoginDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/queryOrgInfoByCondition")
	R<CoreOrganInfo> queryOrgInfoByCondition(@RequestBody OrganInfoQueryDto reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/query/store")
	R<CoreStoreInfo> queryStaticStore(@RequestBody CoreStoreInfo coreStoreInfo, @RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreInnerInvoke/queryCustNameById")
	R<CustNameResultDto> queryCustNameById(@RequestBody CustNameQueryDto reqDto);


}
