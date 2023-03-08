package com.kuye.chydan.api.common.exception;


import com.kuye.chydan.api.common.constant.EnumAware;
import com.kuye.chydan.common.core.exception.BaseException;

/**
 * @author xin.zh
 * @program: woopay
 * @description: 未知异常
 * @date 2021-04-15 15:30:26
 * @Version 1.0
 */
public class UnknownException extends BaseException {
	public UnknownException(EnumAware enumAware, Throwable e) {
		super(enumAware, e);
	}

	public UnknownException(EnumAware enumAware) {
		super(enumAware);
	}

	public UnknownException(String errorCode, String errorMsg) {
		super(errorCode, errorMsg);
	}

	public UnknownException(String errorCode, String errorMsg, Throwable e) {
		super(errorCode, errorMsg, e);
	}

	public UnknownException(EnumAware enumAware, String... value){
		super(enumAware, value);
	}
}
