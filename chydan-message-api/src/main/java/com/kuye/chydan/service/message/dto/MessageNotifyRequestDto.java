package com.kuye.chydan.service.message.dto;

import com.kuye.chydan.common.core.dto.v2.Validate;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author Nemo
 * @description TODO
 * @createTime 2021/4/9 10:14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "消息通知请求DTO")
public class MessageNotifyRequestDto implements Serializable, Validate {

	/**
	 * 事件编号
	 */
	@ApiModelProperty(value = "事件编号")
	private String eventId;

	/**
	 * 用户编号
	 */
	@ApiModelProperty(value = "用户编号")
	private String userId;

	/**
	 * 用户类型
	 */
	@ApiModelProperty(value = "用户类型")
	private String userType;

	/**
	 * 任务参数
	 */
	@ApiModelProperty(value = "任务参数")
	private EventParam eventParam;

	/**
	 * 事件内容
	 */
	@ApiModelProperty(value = "事件内容, 限定为JSON格式")
	private String eventContent;

	@Override
	public void validateParam() {
//		if (StringUtils.isEmpty(eventId)) {
//			throw new MessageNotifyException(ParamExceptionEnum.LACK_EVENT_ID);
//		}
	}
}
