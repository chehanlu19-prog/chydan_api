package com.kuye.chydan.service.core.dto.req;

import lombok.Data;

/**
 * 还款提醒弹窗
 */
@Data
public class RepayRemindPopupDto {

    private String customerId;

    private String openId;

    private String ipAddress;

    private String eventType;

    private String remark;

    private String userBehavior;
}
