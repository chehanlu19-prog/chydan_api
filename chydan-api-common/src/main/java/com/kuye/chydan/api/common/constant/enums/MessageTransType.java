package com.kuye.chydan.api.common.constant.enums;


import com.kuye.chydan.api.common.constant.EnumAware;

/**
 * @version 1.0
 * @Description
 * @Author li.xiang
 * @Date 2023/01/04 17:03:07
 */
public enum MessageTransType implements EnumAware {

	BIZ_PAY_RESULT("BIZ_PAY_RESULT", "交易-支付结果通知"),
	BIZ_PAY_NEW_RESULT("BIZ_PAY_NEW_RESULT", "交易-新支付结果通知"),
	BIZ_REPAY_RESULT("BIZ_REPAY_RESULT", "交易-还款结果通知"),
	BIZ_REFUND_RESULT("BIZ_REFUND_RESULT", "交易-退款结果通知"),
	BIZ_REFUND_REPAY_RESULT("BIZ_REFUND_REPAY_RESULT", "交易-退款结果通知（资方退用户）"),
	MALL_PAY_RESULT("MALL_PAY_RESULT", "商城-支付成功通知"),
	MALL_EXPRESS("MALL_EXPRESS", "商城-门店取货"),
	MALL_PICKUP("MALL_PICKUP", "商城-快递"),
	MALL_PAY_TIME_OUT("MALL_PAY_TIME_OUT", "商城-支付超时通知"),
	WAIT_PAY_REMIND_ONE("WAIT_PAY_REMIND_ONE", "待付款提醒-单笔"),
	WAIT_PAY_REMIND_MORE("WAIT_PAY_REMIND_MORE", "待付款提醒-多笔"),
	EXPIRE_REMIND("EXPIRE_REMIND", "到期提醒-单笔"),
	EXPIRE_REMIND_MORE("EXPIRE_REMIND_MORE", "到期提醒-多笔"),
	OVERDUE_WARN("OVERDUE_WARN", "逾期预警-单笔"),
	OVERDUE_WARN_MORE("OVERDUE_WARN_MORE", "逾期预警-多笔"),
	OVERDUE_REMIND("OVERDUE_REMIND", "逾期提醒-单笔"),
	OVERDUE_REMIND_MORE("OVERDUE_REMIND_MORE", "逾期提醒-多笔"),
	RECON_COMP("RECON_COMP", "对账完成通知"),
	MONTH_RECON_COMP("MONTH_RECON_COMP", "月对账完成通知"),
	RECON_EXCE("RECON_EXCE", "对账异常通知"),
	RECON_ACCOUNT_EXCE("RECON_ACCOUNT_EXCE", "对账账务异常通知"),
	MCH_SETTLE_EXCE("MCH_SETTLE_EXCE", "商户资金结算异常通知"),
	DEPOSIT_WITHDRAW("DEPOSIT_WITHDRAW", "保证金提现通知"),
	DEPOSIT_RECHARGE("DEPOSIT_RECHARGE", "保证金充值到账通知"),
	DEPOSIT_RECON("DEPOSIT_RECON", "保证金对账异常通知"),
	WITHDRAW_LIMIT_AMT_CHANGE("WITHDRAW_LIMIT_AMT_CHANGE", "不可提现余额更改邮件预警"),
	FUNDER_AMT_DEFECT("FUNDER_AMT_DEFECT", "资方资金余额不足预警"),
	BIZ_EXCE("BIZ_EXCE", "交易异常通知"),
	CONTRACT_EXCE("CONTRACT_EXCE", "合同异常通知"),
	DEPOSIT_EXCE("DEPOSIT_EXCE", "保证金异常通知"),
	REPAY_REMIND_EXCE("REPAY_REMIND_EXCE", "还款提醒发消息中心异常通知"),
	REPAY_MONITOR("REPAY_MONITOR", "还款通知监控"),
	EXCE_EMAIL_REMIND("EXCE_EMAIL_REMIND", "失败邮件提醒"),
	CUSTOMER_FEEDBACK("CUSTOMER_FEEDBACK", "商城客户反馈"),
	NEW_CUST_NOTIFY("NEW_CUST_NOTIFY","新用户通知"),
	DEPOSIT_LESS_NOTIFY("DEPOSIT_LESS_NOTIFY","保证金不足邮件通知"),
	DEPOSTI_PURCHASE_NOTIFY("DEPOSTI_PURCHASE_NOTIFY","保证金资方通知已放款需回购"),
	FUNDER_LOAN_NOTIFY("FUNDER_LOAN_NOTIFY","资方放款通知"),
	CUSTOMER_REFUND_NOTIFY("CUSTOMER_REFUND_NOTIFY","客户退款通知"),
	MERCHANT_REFUND_NOTIFY("MERCHANT_REFUND_NOTIFY","商户退款通知"),
	CUSTOMER_REPAY_NOTIFY("CUSTOMER_REPAY_NOTIFY","客户还款通知"),

	;
	private String code;
	private String name;


	MessageTransType(String code, String name) {
		this.code = code;
		this.name = name;
	}

	@Override
	public String getCode() {
		return code;
	}

	@Override
	public String getMsg() {
		return name;
	}


}
