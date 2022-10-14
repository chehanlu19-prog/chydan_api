package com.kuye.chydan.service.order.dto.account;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 资金结算
 * @author hwx
 * @date 2022-10-13 20:41:04
 */
@Data
@ApiModel(value = "资金结算请求DTO")
public class SettleBalanceReqDto implements Serializable {

    @ApiModelProperty(value="结算编号")
    private String settleId;

    @ApiModelProperty(value="用户id")
    private String userId;

    @ApiModelProperty(value="用户类型")
    private String userType;

    @ApiModelProperty(value="通道id")
    private String galleryId;

    @ApiModelProperty(value="账户号")
    private String acctNo;

    @ApiModelProperty(value="付款电子账簿号")
    private String payBookNo;

    @ApiModelProperty(value="收款电子账簿号")
    private String recvBookNo;

    @ApiModelProperty(value="应结金额")
    private String shouldSettleAmount;

    @ApiModelProperty(value="结算描述")
    private String description;

}