package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ali.lv
 * @version 1.0
 * @desc
 * @date 2022/7/19 16:55
 */
@Data
public class MsgSendCountResultDto {

	@ApiModelProperty("类型")
	private String sendType;

	@ApiModelProperty("应发条数")
	private int shouldSendNum;

	@ApiModelProperty("短信成功条数")
	private int msgSuccNum;

	@ApiModelProperty("短信失败条数")
	private int msgFailNum;

	@ApiModelProperty("短信失败原因")
	private String msgFailReason;

	@ApiModelProperty("微信成功条数")
	private int wechatSuccNum;

	@ApiModelProperty("微信失败条数")
	private int wechatFailNum;

	@ApiModelProperty("微信失败原因")
	private String wechatFailReason;



}
