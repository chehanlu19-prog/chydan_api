package com.kuye.chydan.service.market.dto.resp.settle;

import lombok.Data;

/**
 * Description:自由薪响应公共接口
 * User: li.xiang
 * Date:2023/2/21 15:35
 */
@Data
public class FreePayCommRespDto {

	/**
	 * 响应吗
	 */
	private String code;
	/**
	 * 响应描述
	 */
	private String msg;
	/**
	 * 请求流水号
	 */
	private String request_id;
	/**
	 * 响应数据
	 */
	private String data;
	/**
	 * 密钥
	 */
	private String appkey;

}
