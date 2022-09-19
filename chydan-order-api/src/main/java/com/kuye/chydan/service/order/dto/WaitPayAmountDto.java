package com.kuye.chydan.service.order.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author hanguishuai
 */

@Data
@ApiModel("小程序首页待支付金额")
public class WaitPayAmountDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("总的待支付金额")
    private String totalAmount;

    @ApiModelProperty("最近一次待支付")
    private String recentlyAmount;
}
