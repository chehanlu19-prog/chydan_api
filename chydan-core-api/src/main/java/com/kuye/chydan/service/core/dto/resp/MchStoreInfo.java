package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description
 * @date 2022-10-14 17:49
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel("商户门店信息列表")
public class MchStoreInfo {

	/**
	 * 机构编号
	 */
	@ApiModelProperty(value="机构编号")
	private String organId;



	/**
	 * 门店编号
	 */
	@ApiModelProperty(value="门店编号")
	private String storeId;

	/**
	 * 门店名称
	 */
	@ApiModelProperty(value="门店名称")
	private String storeName;
}
