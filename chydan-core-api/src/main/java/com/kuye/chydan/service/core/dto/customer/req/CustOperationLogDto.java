package com.kuye.chydan.service.core.dto.customer.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 客户操作日志dto
 */
@Data
public class CustOperationLogDto {

    /**
     * 客户id
     */
    @ApiModelProperty(value="客户id")
    private String customerId;

    /**
     * WX_APP - 微信小程序APP  -APP
     */
    @ApiModelProperty(value="WX_APP - 微信小程序APP  -APP")
    private String source;

    /**
     * 请求地址
     */
    @ApiModelProperty(value="请求地址")
    private String remoteAddr;

    /**
     * agent
     */
    @ApiModelProperty(value="agent")
    private String userAgent;

    /**
     * 请求url
     */
    @ApiModelProperty(value="请求url")
    private String url;

    /**
     * 请求uri
     */
    @ApiModelProperty(value="请求uri")
    private String uri;

    /**
     * 请求方法
     */
    @ApiModelProperty(value="请求方法")
    private String method;

    /**
     * 请求内容
     */
    @ApiModelProperty(value="请求内容")
    private Object reqData;

    /**
     * 响应内容
     */
    @ApiModelProperty(value="响应内容")
    private Object respData;

    /**
     * 响应码
     */
    @ApiModelProperty(value="响应码")
    private String respCode;

    /**
     * 响应码描述
     */
    @ApiModelProperty(value="响应码描述")
    private String respMsq;

    /**
     * 处理时间
     */
    @ApiModelProperty(value="处理时间")
    private Long time;

    /**
     * 说明
     */
    @ApiModelProperty(value="说明")
    private String describe;

    /**
     * 备注
     */
    @ApiModelProperty(value="备注")
    private String remark;
}
