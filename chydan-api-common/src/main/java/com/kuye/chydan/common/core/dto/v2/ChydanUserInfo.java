package com.kuye.chydan.common.core.dto.v2;

import lombok.Data;

@Data
public class ChydanUserInfo {

    /**
     * 用户ID
     */
    private String customerId;

    /**
     * 部门ID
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

    /**
     * 机构编号
     */
    private String openid;

    /**
     * 机构名称
     */
    private String unionid;

    /**
     * 机构类型
     */
    private String status;


    /**
     * 机构类型
     */
    private String password;
}
