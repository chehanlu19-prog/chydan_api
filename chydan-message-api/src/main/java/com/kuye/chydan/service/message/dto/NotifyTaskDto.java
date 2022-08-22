package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author taoye
 * @version 1.0
 * @desc
 * @date 2022/7/17 23:42
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotifyTaskDto {

	/**
	 * 任务编号
	 */
	@ApiModelProperty(value="任务编号")
	private String taskId;

	/**
	 * 事件编号
	 */
	@ApiModelProperty(value="事件编号")
	private String eventId;

	/**
	 * 任务参数
	 */
	@ApiModelProperty(value="任务参数")
	private String taskParam;

	/**
	 * 事件内容
	 */
	@ApiModelProperty(value="事件内容")
	private String content;

	/**
	 * 任务目标
	 */
	@ApiModelProperty(value="任务目标")
	private String destination;

	/**
	 * 任务执行结果: A-未执行, B-执行中,C-通知失败, D-通知成功，E-回写业务系统失败，F-任务完成，G-等待下次通知
	 */
	@ApiModelProperty(value="任务执行结果: A-未执行, B-执行中,C-通知失败, D-通知成功，E-回写业务系统失败，F-任务完成，G-等待下次通知")
	private String result;

	/**
	 * 任务结果描述
	 */
	@ApiModelProperty(value="任务结果描述")
	private String msg;

	/**
	 * sendCnt
	 */
	@ApiModelProperty(value="sendCnt")
	private Integer sendCnt;

	/**
	 * 下次通知时间
	 */
	@ApiModelProperty(value="下次通知时间")
	private String nextNotifyTime;

	/**
	 * metaData
	 */
	@ApiModelProperty(value="metaData")
	private String metaData;

	/**
	 * createdTime
	 */
	@ApiModelProperty(value="createdTime")
	private LocalDateTime createdTime;

	/**
	 * updatedTime
	 */
	@ApiModelProperty(value="updatedTime")
	private LocalDateTime updatedTime;
}
