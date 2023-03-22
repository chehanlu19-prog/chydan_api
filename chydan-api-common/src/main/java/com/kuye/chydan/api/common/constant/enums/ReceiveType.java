package com.kuye.chydan.api.common.constant.enums;

import com.kuye.chydan.api.common.constant.EnumAware;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2023/3/22 15:28
 */
public enum ReceiveType implements EnumAware {

	F("F", "资方"),
	M("M", "商户"),
	C("C", "用户"),
	D("D", "营销"),

	;
	private String code;
	private String name;


	ReceiveType(String code, String name) {
		this.code = code;
		this.name = name;
	}

	@Override
	public String getCode() {
		return null;
	}

	@Override
	public String getMsg() {
		return null;
	}
}
