package com.kuye.chydan.common.core.dto.v2;

import com.kuye.chydan.common.core.constant.ResultCode;
import lombok.Data;

import java.io.Serializable;

/**
 * @author hanlu.che
 * @date 2022/8/17 14:46
 */

@Data
public class SingleResponse<T> extends Response implements Serializable {
	private T data;

	public SingleResponse() {
	}

	public static SingleResponse buildFailure(String errCode, String errMessage) {
		SingleResponse response = new SingleResponse();
		response.setSuccess(false);
		response.setErrCode(errCode);
		response.setErrMessage(errMessage);
		return response;
	}

	public static <T> SingleResponse<T> buildSuccess(T data) {
		SingleResponse response = new SingleResponse();
		response.setSuccess(true);
		response.setErrCode(ResultCode.SUCCESS.getCode());
		response.setErrMessage(ResultCode.SUCCESS.getMsg());
		response.setData(data);
		return response;
	}

	public static <T> SingleResponse<T> build(boolean result, String errCode, String errMessage, T data) {
		SingleResponse response = new SingleResponse();
		response.setSuccess(result);
		response.setErrCode(errCode);
		response.setErrMessage(errMessage);
		response.setData(data);
		return response;
	}

	public T getData() {
		return this.data;
	}

	public void setData(T data) {
		this.data = data;
	}
}
