package com.kuye.chydan.service.core.dto.wechat;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class WechatRegisterDto {

    private String code;

    @ApiModelProperty(value="第三方账号唯一id")
    private String socialAppId;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="第三方openId")
    private String socialOpenId;

    private String sourceType;
}
