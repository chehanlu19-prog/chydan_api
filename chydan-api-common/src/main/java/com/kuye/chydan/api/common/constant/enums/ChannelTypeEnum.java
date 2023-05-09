package com.kuye.chydan.api.common.constant.enums;


import com.kuye.chydan.api.common.constant.EnumAware;

/**
 * 发送渠道类型枚举
 *
 * @author hwx
 */

public enum ChannelTypeEnum implements EnumAware {

	IM("IM", "IM(站内信)"),
	MESSAGE("MESSAGE", "message(通知栏)"),
	SMS("SMS", "sms(短信)"),
	SMS_ALI("SMS_ALI", "sms(阿里云短信)"),
	EMAIL("EMAIL", "email(邮件)"),
	OFFICIAL_ACCOUNT("OFFICIAL_ACCOUNT", "officialAccounts(服务号)"),
	MINI_PROGRAM("MINI_PROGRAM", "miniProgram(小程序)"),
	ENTERPRISE_WE_CHAT("ENTERPRISE_WE_CHAT", "enterpriseWeChat(企业微信)"),
	DING_DING_ROBOT("DING_DING_ROBOT", "dingDingRobot(钉钉机器人)"),
	DING_DING_WORK_NOTICE("DING_DING_WORK_NOTICE", "dingDingWorkNotice(钉钉工作通知)"),
	ENTERPRISE_WE_CHAT_ROBOT("ENTERPRISE_WE_CHAT_ROBOT", "enterpriseWeChat(企业微信机器人)"),
	FEI_SHU_ROBOT("FEI_SHU_ROBOT", "feiShuRoot(飞书机器人)"),
	ALIPAY_MINI_PROGRAM("ALIPAY_MINI_PROGRAM", "alipayMiniProgram(支付宝小程序)"),
	HTTP("HTTP", "http通知"),
	;

	/**
	 * 编码值
	 */
	private String code;

	/**
	 * 描述
	 */
	private String name;

	ChannelTypeEnum(String code, String name) {
		this.code = code;
		this.name = name;
	}

	/**
	 * 通过code获取enum
	 *
	 * @param code
	 * @return
	 */
	public static ChannelTypeEnum getEnumByCode(String code) {
		ChannelTypeEnum[] values = values();
		for (ChannelTypeEnum value : values) {
			if (value.getCode().equals(code)) {
				return value;
			}
		}
		return null;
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
