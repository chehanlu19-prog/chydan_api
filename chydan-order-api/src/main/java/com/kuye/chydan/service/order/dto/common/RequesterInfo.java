package com.kuye.chydan.service.order.dto.common;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 请求方信息
 * @author hanlu.che
 * @date 2022/8/17 10:49
 */

@Data
public class RequesterInfo {
	/**
	 * 请求方ID
	 */
	private String sourceId;
	/**
	 * 请求方类型
	 */
	private String sourceType;
	/**
	 * 请求时间
	 */
	private LocalDateTime reqTime;

}
