package com.kuye.chydan.service.core.dto.resp;

import lombok.Data;

/**
 * Description:
 * User: li.xiang
 * Date:2023/1/4 14:16
 */
@Data
public class SignRespDto {

	/**
	 * 加签后的密钥
	 */
	private String key;

	/**
	 * 加签后的内容
	 */
	private String context;

}
