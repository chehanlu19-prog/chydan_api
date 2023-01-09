package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author li.xiang
 * @version 1.0
 * @desc 通知任务查询Dto
 * @date 2023/01/09 15:07
 */
@Data
public class NotifyTaskQueryRespDto {

	@ApiModelProperty(value = "任务编号")
	private String taskId;

	@ApiModelProperty(value = "事件名称")
	private String eventName;

	@ApiModelProperty(value = "业务编号")
	private String bizNo;

	@ApiModelProperty(value = "接收方内容")
	private String receiverContent;

	@ApiModelProperty(value = "发送内容")
	private String sendContent;

	@ApiModelProperty(value = "接收方")
	private String receiver;

	@ApiModelProperty(value = "状态")
	private String status;

	@ApiModelProperty(value = "发送次数")
	private String sendCnt;

	@ApiModelProperty(value = "下次发送时间")
	private String nextNotifyTime;

	@ApiModelProperty(value = "接收方编号")
	private String receiverId;

	@ApiModelProperty(value = "接收方类型")
	private String receiverType;

	@ApiModelProperty(value = "响应内容")
	private String respContent;

	@ApiModelProperty(value = "创建时间")
	private LocalDateTime createdTime;
}
