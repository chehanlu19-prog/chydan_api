package com.kuye.chydan.service.message.dto;

import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc 短信发送失败，预警邮件dto
 * @date 2022/7/20 13:55
 */
@Data
public class MsgSendCountDto {

	private String mouth;

	private String day;

	private String content;
}
