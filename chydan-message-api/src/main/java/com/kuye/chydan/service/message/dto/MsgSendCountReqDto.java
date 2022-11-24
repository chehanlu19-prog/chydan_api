package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author taoye
 * @version 1.0
 * @desc
 * @date 2022/7/19 16:55
 */
@Data
public class MsgSendCountReqDto {

	@ApiModelProperty("起始时间")
	private LocalDateTime startTime;

	@ApiModelProperty("结束时间")
	private LocalDateTime endTime;

	@ApiModelProperty("类型")
	private int type; //1-待付款 2-逾期预警 3-逾期提醒 7-到期提醒

	@ApiModelProperty("发送状态")
	private int result; //1-成功 2-失败

}
