package com.kuye.chydan.service.message.dto;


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
public class MessageNotifyRequestDto implements Serializable {

	/**
	 * 事件编号
	 */
	@ApiModelProperty(value = "事件编号")
	private String eventId;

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

}
