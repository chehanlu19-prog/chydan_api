package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @author taoye
 * @description 异步通知结果入参
 * @date 2023-01-03 14:58
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AsyncReqDto {

	@ApiModelProperty("回执编号")
	private String logRecvNo;

	@ApiModelProperty("状态码")
	private String statusMessage;

	@ApiModelProperty("状态码释义")
	private String messageInfo;

	@ApiModelProperty("手机号")
	private String mobile;

	@ApiModelProperty("时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String sendTime;
}
