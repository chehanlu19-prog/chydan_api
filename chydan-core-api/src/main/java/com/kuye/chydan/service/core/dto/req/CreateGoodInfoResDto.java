package com.kuye.chydan.service.core.dto.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/9/2 11:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateGoodInfoResDto {

	private String storeName;

	private String cardName;

	private String cardUrl;
}
