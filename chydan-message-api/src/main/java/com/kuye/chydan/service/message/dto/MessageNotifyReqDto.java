package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @author taoye
 * @version 1.0
 * @desc 短信平台通知拆蛋⽅短信通知结果状态dto
 * @date 2022/7/14 15:07
 */
@Data
public class MessageNotifyReqDto {

	@ApiModelProperty(value = "任务编号")
	private String taskNo;

	@ApiModelProperty(value = "状态码")
	private String statusMessage;

	@ApiModelProperty(value = "状态码释义")
	private String messageInfo;

	@ApiModelProperty(value = "手机号")
	private String mobile;

	@ApiModelProperty(value = "时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String sendTime;
}
