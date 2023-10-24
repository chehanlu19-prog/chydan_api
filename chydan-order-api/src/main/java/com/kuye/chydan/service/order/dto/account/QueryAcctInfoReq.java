package com.kuye.chydan.service.order.dto.account;

import com.kuye.chydan.common.core.dto.Page;
import lombok.Data;

import java.util.List;

/**
 * @author ：hwx
 * @date ：Created in 2022/8/29 09:24
 * @description：
 * @modified By：
 * @version:
 */
@Data
public class QueryAcctInfoReq {
    /**
     * 机构编号
     */
    private String userId;

    /**
     * 通道编号
     */
    private String galleryId;

    /**
     * 机构类型
     */
    private String userType;

    /**
     * 通道用户id
     */
    private String galleryUserId;

    /**
     * 账户状态
     */
    private String status;

    /**
     * 账号号
     */
    private String acctNo;

    /**
     * 账户名称
     */
    private String acctName;

    private String bookNo;

    private String bookName;

    private String bookType;

    private Page page;

    private String autoWithdraw;

    /**
     * 机构编号
     */
    private List<String> organIds;

    /**
     * 合作方id
     */
    private String partnerId;
}
