package com.kuye.chydan.service.order.constant.enums;

import com.kuye.chydan.common.core.constant.enums.EnumAware;

/**
 * @author taoye
 * @version 1.0
 * @desc 用户订单列表查询
 * @date 2022/8/17 16:15
 */
public enum OrderCustListQueryEnum  implements EnumAware {
	ALL("ALL", "查询所有"),
	WAIT_PAY("WAIT_PAY", "待支付"),
	WAIT_REPAY("WAIT_REPAY", "待还款"),
	WAIT_REPAY_14("WAIT_REPAY_14", "查询14天内待还款"),
	COMPLET("COMPLET", "已完成"),
	WAIT_REPAY_OVERDUE("WAIT_REPAY_OVERDUE", "已逾期");
	private String code;
	private String msg;

	OrderCustListQueryEnum(String code, String msg) {
		this.code = code;
		this.msg = msg;
	}

	@Override
	public String getCode() {
		return code;
	}

	@Override
	public String getMsg() {
		return msg;
	}
}
