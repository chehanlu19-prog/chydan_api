package com.kuye.chydan.service.core.dto.req;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.annotation.Validated;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ：hwx
 * @date ：Created in 2022/10/26 11:27
 * @description：用户首单记录请求体
 * @modified By：
 * @version:
 */
@Data
public class CustFirstOrderReq {

    @NotNull
    @ApiModelProperty("客户号")
    private String customerId;

    @NotNull
    @ApiModelProperty("商户号")
    private String merchantId;

    @NotNull
    @ApiModelProperty("订单类型 FULL_PAY-全款付 CHYDAN_PAY-四次双周付")
    private String orderType;

    @NotNull
    @ApiModelProperty("订单id")
    private String orderId;
}
