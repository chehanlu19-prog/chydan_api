package com.kuye.chydan.service.core.dto.wechat;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ChydanUserResp {

    /**
     * 客户ID
     */
    private String customerId;

    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 昵称
     */
    private String nickname;

    @ApiModelProperty(value="第三方账号唯一id")
    private String socialAppId;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="第三方openId")
    private String socialOpenId;

    /**
     * 状态
     */
    private String status;


    /**
     * 密码
     */
    private String password;

    private String socialType;
}
