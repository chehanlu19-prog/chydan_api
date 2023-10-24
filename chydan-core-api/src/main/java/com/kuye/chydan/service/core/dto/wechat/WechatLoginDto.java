package com.kuye.chydan.service.core.dto.wechat;

import lombok.Data;

@Data
public class WechatLoginDto {

    private String code;

    private String sourceType;
}
