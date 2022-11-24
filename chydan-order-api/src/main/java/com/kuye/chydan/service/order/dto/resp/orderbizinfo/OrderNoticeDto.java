package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @description:
 * @author: ali.lv
 * @create: 2022/8/19 11:23 上午
 **/

@Data
public class OrderNoticeDto  {
    @ApiModelProperty("订单标题")
    private String subject;

    @ApiModelProperty("订单总金额")
    private String orderAmt;

    @ApiModelProperty("订单应付金额")
    private String paidAmt;


    @ApiModelProperty("禁用分期标识")
    private String disableStg;
}
