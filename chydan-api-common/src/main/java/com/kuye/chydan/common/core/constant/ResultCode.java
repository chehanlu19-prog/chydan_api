package com.kuye.chydan.common.core.constant;

/**
 * @author taoye
 * @version 1.0
 * @desc 对管理端返回的code,msg
 * @date 2022/5/11 14:44
 */
public enum ResultCode {
	WAIT("WAIT","待处理"),
	PROCESSING("PROCESSING","处理中"),
	SUCCESS("SUCCESS","交易成功"),
	CANCEL("CANCEL","交易取消"),
	CLOSED("CLOSED","交易关闭"),
	FAILED("FAIL","交易失败"),
	UNKNOWN_EXCEPTION("UNKNOWN_EXCEPTION", "未知异常"),
	UNKNOWN_ERROR("UNKNOWN_ERROR", "系统异常"),
	DB_ERROR("SYS_ERROR_DB","数据库异常");

	private String code;
	private String msg;

	ResultCode(String code, String msg) {
		this.code = code;
		this.msg = msg;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

}
