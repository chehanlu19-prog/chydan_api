package com.kuye.chydan.service.order.dto.common;

import com.kuye.chydan.common.core.annotation.NotNull;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

/**
 * @description:订阅通知
 * @author: ali.lv
 * @create: 2022/1/7 2:55 下午
 **/
@Data
@ApiModel(value = "订阅通知请求业务参数")
public class SubscribeDto {

	@NotNull
	private List<SubscribeList> subscribeList;

/*	@Override
	public void validateParam() {
		//必输性校验
		ParamValidateUtils.validate(this);
	}*/
}
