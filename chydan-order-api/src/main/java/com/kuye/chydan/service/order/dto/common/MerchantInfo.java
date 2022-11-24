package com.kuye.chydan.service.order.dto.common;

import lombok.*;

/**
 * @description:商户信息
 * @author: ali.lv
 * @create: 2022/8/16 4:11 下午
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MerchantInfo {

	/**
	 * 商户号
	 */
	private String merchantId;

	/**
	 * 商户名称
	 */
	private String merchantName;

	/**
	 * 商家小程序ID
	 */
	private String merchantAppId;

	/**
	 * 商户别名
	 */
	private String aliaseName;

	/**
	 * 门店Id
	 */
	private String storeId;

	/**
	 * 门店名称
	 */
	private String storeName;
}
