package com.kuye.chydan.service.order.dto.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @version 1.0
 * @Description 商品信息
 * @Author: ali.lv
 * @Date: 2022/8/16 17:41
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GoodInfoList {

	/**
	 * 商品名称
	 */
	private String goodName;

	/**
	 * 商品价格
	 */
	private BigDecimal goodPrice;

	/**
	 * 数量
	 */
	private int quantity;

	/**
	 * 商品图片
	 */
	private String goodImage;

	/**
	 * 品牌名称
	 */
	private String brandName;

	/**
	 * 商品类目
	 */
	private String goodsCategory;

	/**
	 * 商品Id
	 */
	private String goodId;

	private String goodDesc;
}
