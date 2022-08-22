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
 * @date 2022/7/15 10:54
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotifyLogDto {

	/**
	 * 日志编号
	 */
	@ApiModelProperty(value="日志编号")
	private String logId;

	/**
	 * 任务编号
	 */
	@ApiModelProperty(value="任务编号")
	private String taskId;

	/**
	 * eventId
	 */
	@ApiModelProperty(value="eventId")
	private String eventId;

	/**
	 * 通知地址
	 */
	@ApiModelProperty(value="notifyAddr")
	private String notifyAddr;

	/**
	 * 请求内容
	 */
	@ApiModelProperty(value="请求内容")
	private String reqContent;

	/**
	 * 应答内容
	 */
	@ApiModelProperty(value="应答内容")
	private String respContent;

	/**
	 * destination
	 */
	@ApiModelProperty(value="destination")
	private String destination;

	/**
	 * 通知日期yyyyMMdd
	 */
	@ApiModelProperty(value="通知日期yyyyMMdd")
	private String notifyDate;

	/**
	 * 通知时间HHmmss
	 */
	@ApiModelProperty(value="通知时间HHmmss")
	private String notifyTime;

	/**
	 * 通知结果: I-通知中 S-通知成功 F-通知失败
	 */
	@ApiModelProperty(value="通知结果: I-通知中 S-通知成功 F-通知失败")
	private String result;

	/**
	 * 通知结果描述
	 */
	@ApiModelProperty(value="通知结果描述")
	private String msg;

	/**
	 * metaData
	 */
	@ApiModelProperty(value="metaData")
	private String metaData;

	/**
	 * 创建时间
	 */
	@ApiModelProperty(value="创建时间")
	private LocalDateTime createdTime;

	/**
	 * 更新时间
	 */
	@ApiModelProperty(value="更新时间")
	private LocalDateTime updatedTime;

	/**
	 * 任务编号
	 */
	@ApiModelProperty(value="任务编号")
	private String taskNo;
}
