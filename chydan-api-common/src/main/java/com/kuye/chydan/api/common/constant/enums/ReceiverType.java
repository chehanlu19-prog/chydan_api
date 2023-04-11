package com.kuye.chydan.api.common.constant.enums;


import com.kuye.chydan.api.common.constant.EnumAware;

/**
 * @version 1.0
 * @Description
 * @Author li.xiang
 * @Date 2023/03/22 17:03:07
 */
public enum ReceiverType implements EnumAware {


	F("F", "资方"),
	M("M", "商户"),
	C("C", "用户"),
	D("D", "营销"),
	P("P", "平台"),
	;

	private String code;
	private String name;

	ReceiverType(String code, String name) {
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
