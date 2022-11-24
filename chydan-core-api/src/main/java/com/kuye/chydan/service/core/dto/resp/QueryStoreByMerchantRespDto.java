package com.kuye.chydan.service.core.dto.resp;

import lombok.Data;

/**
 * @author taoye
 * @description 根据商户查询门店列表
 * @date 2022-10-25 10:13
 */
@Data
public class QueryStoreByMerchantRespDto {


	private String storeId;

	private String storeName;

}
