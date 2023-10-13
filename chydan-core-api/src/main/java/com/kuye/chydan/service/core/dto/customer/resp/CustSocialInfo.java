package com.kuye.chydan.service.core.dto.customer.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @Description:
 * @Author: weix.hua
 * @CreateTime: 2023-10-13 17:30
 * @Version:
 **/
@Data
public class CustSocialInfo implements Serializable {

    /**
     * 第三方唯一id;unionId等
     */
    @ApiModelProperty(value="第三方唯一id;unionId user_id等")
    private String socialAppId;

    /**
     * 第三方唯一id;unionId等
     */
    @ApiModelProperty(value="第三方openid等")
    private String socialOpenId;

    /**
     * 第三方来源;WX_MINI-微信小程序 ALI_MINI-支付宝小程序
     */
    @ApiModelProperty(value="第三方来源;WX_MINI-微信小程序 ALI_MINI-支付宝小程序 APP-app")
    private String socialType;
}
