package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ：hwx
 * @date ：Created in 2022/10/26 11:27
 * @description：用户首单记录响应体
 * @modified By：
 * @version:
 */
@Data
public class CustFirstOrderResp {

    @ApiModelProperty("客户号")
    private String customerId;

    @ApiModelProperty("商户号")
    private String merchantId;

    /**
     * 新客类型：老客｜平台新客｜四次付老客 ｜商户新客
     */
    @ApiModelProperty("新客类型：NEW_CUST-全平台新客（没有全额付四次付订单） NEW_CUST_FOUR-四次付新客（有全额付但没有四次付订单） OLD_CUST-老客")
    private String custPlatType;

    /**
     * 商户新客类型：老客｜新客
     */
    @ApiModelProperty("商家新客类型：NEW-新客 OLD-老客")
    private String custMchType;
}
