package com.kuye.chydan.common.core.dto.v2;

import com.kuye.chydan.common.core.constant.ResultCode;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @author hanlu.che
 * @date 2022/8/17 14:59
 */

@Data
public class MultiResponse<T> extends Response implements Serializable {
	private int total;
	private Collection<T> data;

	public MultiResponse() {
	}

	public static <T> MultiResponse<T> buildSuccess(Collection<T> data) {
		MultiResponse response = new MultiResponse();
		response.setSuccess(true);
		response.setErrCode(ResultCode.SUCCESS.getCode());
		response.setErrMessage(ResultCode.SUCCESS.getMsg());
		response.setData(data);
		response.setTotal(data.size());
		return response;
	}

	public static MultiResponse buildFailure(String errCode, String errMessage) {
		MultiResponse response = new MultiResponse();
		response.setSuccess(false);
		response.setErrCode(errCode);
		response.setErrMessage(errMessage);
		return response;
	}

	public static <T> MultiResponse<T> build(boolean result, String errCode, String errMessage, Collection<T> data) {
		MultiResponse response = new MultiResponse();
		response.setSuccess(result);
		response.setErrCode(errCode);
		response.setErrMessage(errMessage);
		response.setData(data);
		response.setTotal(data.size());
		return response;
	}

	public List<T> getData() {
		return null == this.data ? new ArrayList() : new ArrayList(this.data);
	}

	public void setData(Collection<T> data) {
		this.data = data;
		this.total = data.size();
	}


}
