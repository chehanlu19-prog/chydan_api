package com.kuye.chydan.service.order.feign;


import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.Response;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.order.dto.quota.CustQuotaCmd;
import com.kuye.chydan.service.order.dto.quota.MchQuotaCmd;
import com.kuye.chydan.service.order.dto.quota.QuotaQueryListReq;
import com.kuye.chydan.service.order.dto.req.QuotaQueryReq;
import com.kuye.chydan.service.order.dto.resp.UserQuotaResp;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * @author hwx
 * @program: woopay
 * @description: 商户/客户额度feign服务
 * @date 2022-08-22 10:56:45
 * @Version 1.0
 */
@Component
@FeignClient(value = "chydan-order-biz", contextId = "ChydanQuotaFeign")
public interface ChydanQuotaFeign {

	/**
	 * 查询额度信息
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/quota/queryQuota")
	SingleResponse<UserQuotaResp> queryQuota(@RequestBody QuotaQueryReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 生成客户额度信息
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/quota/cust/createQuota")
	Response createCustQuota(@RequestBody CustQuotaCmd reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 生成商户额度信息
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/quota/mch/createQuota")
	Response createMchQuota(@RequestBody MchQuotaCmd reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 修改客户额度信息
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/quota/cust/updateQuota")
	Response updateCustQuota(@RequestBody CustQuotaCmd reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 修改商户额度信息
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/quota/mch/updateQuota")
	Response updateMchQuota(@RequestBody MchQuotaCmd reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 查询用户所有额度信息(平台额度，专属额度)
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/quota/listQuota")
	SingleResponse<List<UserQuotaResp>> listQuota(@RequestBody QuotaQueryListReq reqDto, @RequestHeader(SecurityConstants.FROM) String from);

	/**
	 * 修改客户额度信息
	 * @param reqDto
	 * @param from
	 * @return
	 */
	@PostMapping("/api/quota/cust/deleteQuota")
	SingleResponse deleteCustQuota(@RequestBody CustQuotaCmd reqDto, @RequestHeader(SecurityConstants.FROM) String from);

}
