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
	WAIT_PAY_REMIND("WAIT_PAY_REMIND", "待付款提醒-单笔"),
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
	WITHDRAW_LIMIT_AMT_CHANGE("WITHDRAW_LIMIT_AMT_CHANGE", "不可提现余额更改预警"),
	FUNDER_AMT_DEFECT("FUNDER_AMT_DEFECT", "资方资金余额不足预警"),
	BIZ_ORDER_EXCE("BIZ_ORDER_EXCE", "交易异常通知"),

	REPAY_REMIND_EXCE("REPAY_REMIND_EXCE", "还款提醒发消息中心异常通知"),
	REPAY_MONITOR("REPAY_MONITOR", "还款通知监控"),
	EXCE_EMAIL_REMIND("EXCE_EMAIL_REMIND", "失败邮件提醒"),
	NEW_CUST_NOTIFY("NEW_CUST_NOTIFY","新用户下单成功通知"),
	DEPOSIT_LESS_NOTIFY("DEPOSIT_LESS_NOTIFY","保证金不足通知"),
	DEPOSIT_PURCHASE_NOTIFY("DEPOSIT_PURCHASE_NOTIFY","资方撤销放款通知"),


	MALL_PAY_RESULT("MALL_PAY_RESULT", "商城-支付成功通知"),
	MALL_EXPRESS("MALL_EXPRESS", "商城-快递"),
	MALL_PICKUP("MALL_PICKUP", "商城-门店取货"),
	MALL_PAY_TIME_OUT("MALL_PAY_TIME_OUT", "商城-支付超时通知"),
	MALL_ORDER_EXPORT("MALL_ORDER_EXPORT", "商城-订单导出"),
	MALL_CUST_FEEDBACK("MALL_CUST_FEEDBACK", "商城客户反馈"),
	MALL_CUST_LOGIN_CODE("MALL_CUST_LOGIN_CODE", "商城用户登录短信验证码"),
	MALL_ORDER_EXCE("MALL_ORDER_EXCE", "商城订单处理异常通知"),

	MARKET_SETTLE_RATE("MARKET_SETTLE_RATE", "红包码佣金结算超过退款率，结算失败"),
	MARKET_SETTLE_BIZ_FAIL("MARKET_SETTLE_BIZ_FAIL", "红包码佣金结算失败"),
	MARKET_SETTLE_FAIL("MARKET_SETTLE_FAIL", "红包码佣金结算失败（技术）"),
	MARKET_SETTLE_SUCC("MARKET_SETTLE_SUCC", "打款成功通知"),
	MARKET_AUTH_SMS_CODE("MARKET_AUTH_SMS_CODE", "推广员实名短信验证码"),
	MONTH_RECON_EXCE("MONTH_RECON_EXCE", "月对账异常通知"),

	WITHDRAW_TRANS_SMS_CODE("WITHDRAW_TRANS_SMS_CODE","提现/划转短信验证码"),
	BIZ_SYS_ERROR("BIZ_SYS_ERROR", "系统处理异常"),
	CUST_INPUT_CAPTCHA("CUST_INPUT_CAPTCHA","四次付用户实名进件短信验证"),
	CUST_CHG_MOBILE("CUST_CHG_MOBILE","四次付用户修改手机号短信验证"),


	BIZ_REFUND_EXCE("BIZ_REFUND_EXCE","退款处理异常通知"),

	BIZ_DISCOUNT_AMT_NOTICE("BIZ_DISCOUNT_AMT_NOTICE","活动金额预警通知"),

	BIZ_DISCOUNT_END_NOTICE("BIZ_DISCOUNT_END_NOTICE","活动结束预警通知"),
	LOAN_MONITOR_B_NOTICE("LOAN_MONITOR_B_NOTICE","贷中监控B预警通知"),
	LOAN_MONITOR_C_NOTICE("LOAN_MONITOR_C_NOTICE","贷中监控C预警通知"),

	AUTO_WITHDRAW_SMS("AUTO_WITHDRAW_SMS","自动提现开关短信验证码"),

	RECHARGE_WITHDRAW_EXEC("RECHARGE_WITHDRAW_EXEC","充值提现处理异常预警"),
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
