package com.kuye.chydan.common.core.dto.v2;

import com.kuye.chydan.common.core.constant.ResultCode;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author hanlu.che
 * @date 2022/8/17 14:21
 */

@Data
@Builder
@AllArgsConstructor
@Accessors(chain = true)
@ApiModel(value = "响应信息主体")
public class Response implements Serializable {
	private static final long serialVersionUID = 1L;
	private boolean isSuccess;
	private String errCode;
	private String errMessage;

	public Response() {
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public boolean isSuccess() {
		return this.isSuccess;
	}


	public static Response buildSuccess() {
		Response response = new Response();
		response.setSuccess(true);
		response.setErrCode(ResultCode.SUCCESS.getCode());
		response.setErrMessage(ResultCode.SUCCESS.getMsg());
		return response;
	}

	public static Response buildFailure(String errCode,String ErrMessage) {
		Response response = new Response();
		response.setSuccess(false);
		response.setErrCode(errCode);
		response.setErrMessage(ErrMessage);
		return response;
	}

	public static Response buildFailure(ResultCode resultCode) {
		Response response = new Response();
		response.setSuccess(false);
		response.setErrCode(resultCode.getCode());
		response.setErrMessage(resultCode.getMsg());
		return response;
	}


	public String toString() {
		return "Response [isSuccess=" + this.isSuccess + ", errCode=" + this.errCode + ", errMessage=" + this.errMessage + "]";
	}



}
