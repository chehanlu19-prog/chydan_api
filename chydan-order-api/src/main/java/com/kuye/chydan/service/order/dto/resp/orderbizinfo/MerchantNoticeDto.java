package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import lombok.Data;

/**
 * @Description
 *   @Author lvzhen
 *   @Date 2022/10/27 11:08:27
 *  @version 1.0
 */
@Data
public class MerchantNoticeDto {

	/**
	 * 商户号
	 */
	private String merchantId;

	/**
	 * 商户名称
	 */
	private String merchantName;
}
