package com.kuye.chydan.service.order.dto.req.loan;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.service.order.dto.common.SubscribeList;
import lombok.Data;

import java.util.List;

/**
 * @description:订阅通知
 * @author: ali.lv
 * @create: 2022/1/7 2:55 下午
 **/
@Data
public class SubscribeReqDto  {

	@NotNull
	private List<SubscribeList> subscribeList;

	/*@Override
	public void validateParam() {
		//必输性校验
		ParamValidateUtils.validate(this);
	}*/
}
