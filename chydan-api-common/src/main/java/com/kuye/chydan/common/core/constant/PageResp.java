package com.kuye.chydan.common.core.constant;

import lombok.Data;

/**
 * @author ：hwx
 * @date ：Created in 2022/11/21 16:07
 * @description：
 * @modified By：
 * @version:
 */
@Data
public class PageResp {
    private long current;

    private long size;

    private long total;
}
