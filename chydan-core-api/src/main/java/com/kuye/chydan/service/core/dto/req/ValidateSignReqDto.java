package com.kuye.chydan.service.core.dto.req;

import lombok.Data;

/**
 * Description:
 * User: li.xiang
 * Date:2023/1/4 14:19
 */
@Data
public class ValidateSignReqDto {

	/**
	 * 调用方，不送默认: ALL
	 * ALL 不限
	 * MESSAGE 消息中心
	 */
	private String caller;
	/**
	 * 机构号
	 */
	private String organId;
	/**
	 * 验签内容
	 */
	private String context;

}
