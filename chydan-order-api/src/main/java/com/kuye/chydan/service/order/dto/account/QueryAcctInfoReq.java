package com.kuye.chydan.service.order.dto.account;

import lombok.Data;

/**
 * @author ：hwx
 * @date ：Created in 2022/8/29 09:24
 * @description：
 * @modified By：
 * @version:
 */
@Data
public class QueryAcctInfoReq {
    private String userId;

    private String galleryId;

    private String userType;
}
