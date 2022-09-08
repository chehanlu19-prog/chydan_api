package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author taoye
 * @version 1.0
 * @desc
 * @date 2022/9/8 18:03
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("商品信息")
public class GoodInfo {


	@ApiModelProperty("商品名称")
	private String goodName;

	@ApiModelProperty("商品价格")
	private BigDecimal goodPrice;

	@ApiModelProperty("商品价格")
	private Integer quantity;

	@ApiModelProperty("商品图片")
	private String goodImage;

	@ApiModelProperty("品牌名称")
	private String brandName;

	@ApiModelProperty("商品类目")
	private String goodsCategory;


	@ApiModelProperty("商品ID")
	private String goodId;

}
