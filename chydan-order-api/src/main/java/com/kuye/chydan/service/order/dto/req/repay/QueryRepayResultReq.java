package com.kuye.chydan.service.order.dto.req.repay;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ：ali.lv
 * @date ：Created in 2022/8/30
 * @description：还款结果查询（支持合并还款）
 * @modified By：
 * @version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QueryRepayResultReq{

    private String repayOrderId;

	public static QueryRepayResultReq build(String repayOrderId) {
		return new QueryRepayResultReq(repayOrderId);
	}

}
