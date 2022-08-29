package com.kuye.chydan.service.order.feign;

import com.kuye.chydan.common.core.constant.SecurityConstants;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.order.dto.account.QueryAcctInfoReq;
import com.kuye.chydan.service.order.dto.account.QueryAcctInfoRespInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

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

}
