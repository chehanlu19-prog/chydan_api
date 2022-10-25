package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author taoye
 * @description 根据商户查询门店列表
 * @date 2022-10-25 10:13
 */
@Data
public class QueryStoreByMerchantRespDto {

	/**
	 * 处理结果
	 */
	@ApiModelProperty(value="处理结果")
	private String result;

	/**
	 * 结果描述
	 */
	@ApiModelProperty(value="结果描述")
	private String resultMsg;

	@ApiModelProperty(value="门店列表")
	private List<StoreList> storeList;

	@Data
	public static class StoreList {
		private String storeId;

		private String storeName;
	}
}
