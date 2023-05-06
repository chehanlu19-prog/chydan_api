package com.kuye.chydan.service.core.dto.wechat;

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

    /**
     * openid
     */
    private String openid;

    /**
     * unionid
     */
    private String unionid;

    /**
     * 状态
     */
    private String status;


    /**
     * 密码
     */
    private String password;
}
