package com.kuye.chydan.service.core.api.feign;

import com.kuye.chydan.common.core.constant.Rresult;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.service.core.dto.CustLoginLogDto;
import com.kuye.chydan.service.core.dto.card.OrganCardBatchQueryReqDto;
import com.kuye.chydan.service.core.dto.card.OrganCardQueryReqDto;
import com.kuye.chydan.service.core.dto.card.OrganCardQueryRespDto;
import com.kuye.chydan.service.core.dto.wechat.ChydanUserResp;
import com.kuye.chydan.service.core.dto.wechat.WechatLoginDto;
import com.kuye.chydan.service.core.dto.wechat.WechatRegisterDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import javax.servlet.http.HttpServletRequest;

@FeignClient(name = "chydan-core-biz", contextId = "chydan-core")
@Component
public interface ChydanNewCoreFeign {

    @PostMapping(value = "/newcore/customer/wxmini/login")
    Rresult<ChydanUserResp> wxLogin(@RequestBody WechatLoginDto wechatLoginDto, @RequestHeader(SecurityConstants.FROM) String from);

//    @PostMapping(value = "/newcore/customer/wxmini/register")
//    Rresult<ChydanUserResp> wxRegister(@RequestBody WechatRegisterDto wechatRegisterDto);

    @PostMapping(value = "/newcore/customer/wxmini/saveLoginLog")
    Rresult saveCustLoginLog(@RequestBody CustLoginLogDto custLoginLogDto,@RequestHeader(SecurityConstants.FROM) String from);

	@PostMapping(value = "/coreorganinfo/get/card/batch")
	Rresult<OrganCardQueryRespDto> getOrganCardBatch(@RequestBody OrganCardBatchQueryReqDto reqDto);

	@PostMapping(value = "/coreorganinfo/get/card/info")
	Rresult<OrganCardQueryRespDto> getOrganCard(@RequestBody OrganCardQueryReqDto reqDto);

}
