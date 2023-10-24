package com.kuye.chydan.service.core.dto.customer.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * @version 1.0
 * @Description
 * @Author hwx
 * @Date 2023/02/16 09:23:36
 */
@Data
public class CustQueryRespDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String customerId;

    private String mobile;

    private String customerName;

    private String nickname;

    private String avatar;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="状态;0黑名单 1名单 ｜默认为1")
    private String status;

    /**
     * 第三方唯一id;unionId等
     */
    @ApiModelProperty(value="第三方唯一id;unionId等")
    private String socialAppId;

    /**
     * 第三方唯一id;unionId等
     */
    @ApiModelProperty(value="第三方openid等")
    private String socialOpenId;


    @ApiModelProperty(value="认证状态")
    private String authStatus;

    /**
     * 身份证号
     */
    @ApiModelProperty(value="身份证号")
    private String idNo;

    /**
     * 姓名
     */
    @ApiModelProperty(value="姓名")
    private String idName;

    /**
     * 生日
     */
    @ApiModelProperty(value="生日")
    private String birthday;

    /**
     * 身份归属地
     */
    @ApiModelProperty(value="身份归属地")
    private String idProvince;

    /**
     * 身份归属市
     */
    @ApiModelProperty(value="身份归属市")
    private String idCity;

    /**
     * 手机归属省
     */
    @ApiModelProperty(value="手机归属省")
    private String mobileProvince;

    /**
     * 手机归属市
     */
    @ApiModelProperty(value="手机归属市")
    private String mobileCity;

    /**
     * 新客标识
     */
    @ApiModelProperty(value="新客标识")
    private String newFlag;

    /**
     * 曾用手机号
     */
    @ApiModelProperty(value="曾用手机号")
    private String usedMobile;

    @ApiModelProperty(value="第三方信息map，根据socialType获取")
    private Map<String,CustSocialInfo> socialInfoMap;
}
