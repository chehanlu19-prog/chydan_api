package com.kuye.chydan.service.message.dto;

import com.kuye.chydan.common.core.constant.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @author li.xiang
 * @version 1.0
 * @desc 通知任务查询Dto
 * @date 2023/01/09 15:07
 */
@Data
public class NotifyTaskQueryReqDto extends PageReq {

	@ApiModelProperty(value = "任务编号")
	private String taskId;

	@ApiModelProperty(value = "业务编号")
	private String bizNo;

	@ApiModelProperty(value = "事件名称")
	private String eventName;

	@ApiModelProperty(value = "业务类型")
	private String bizType;

	@ApiModelProperty(value = "接收人编号")
	private String receiverId;

	@ApiModelProperty(value = "接收方类型")
	private String receiverType;

	@ApiModelProperty(value = "执行状态")
	private String status;

	@ApiModelProperty(value = "开始时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String startTime;

	@ApiModelProperty(value = "结束时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String endTime;
}
