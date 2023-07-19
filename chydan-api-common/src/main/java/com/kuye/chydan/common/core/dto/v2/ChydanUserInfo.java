package com.kuye.chydan.common.core.dto.v2;

import lombok.Data;
import lombok.Getter;

@Data
public class ChydanUserInfo {

    /**
     * 用户ID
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
     * 租户ID
     */
    private String nickname;


    private String socialAppId;


    private String socialOpenId;

    /**
     * 状态
     */
    private String status;

    private String socialType;

}
