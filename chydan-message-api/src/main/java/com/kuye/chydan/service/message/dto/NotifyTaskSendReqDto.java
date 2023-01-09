package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author li.xiang
 * @version 1.0
 * @desc 通知任务补发Dto
 * @date 2023/01/09 15:07
 */
@Data
public class NotifyTaskSendReqDto {

	@ApiModelProperty(value = "任务编号")
	private String taskId;

	@ApiModelProperty(value = "接收方内容")
	private String receiverContent;

	@ApiModelProperty(value = "发送内容")
	private String sendContent;

	@ApiModelProperty(value = "接收方")
	private String receiver;

	@ApiModelProperty(value = "接收方编号")
	private String receiverId;

	@ApiModelProperty(value = "接收方类型")
	private String receiverType;
}
