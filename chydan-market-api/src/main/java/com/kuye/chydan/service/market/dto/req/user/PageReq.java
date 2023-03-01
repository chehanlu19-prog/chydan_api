package com.kuye.chydan.service.market.dto.req.user;

import lombok.Data;

/**
 * @author ：hwx
 * @date ：Created in 2022/11/21 16:07
 * @description：
 * @modified By：
 * @version:
 */
@Data
public class PageReq {
    private Integer current;

    private Integer size;

    private Integer total;
}
