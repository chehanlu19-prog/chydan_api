package com.kuye.chydan.common.core.dto.v2;

import lombok.Data;

@Data
public class ChydanPayResp {

    private String accessToken;

    private String refreshToken;

    private String tokenType;

    private int expiresIn;

    private ChydanUserInfo customerInfo;

}