package com.kuye.chydan.service.order.dto.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/4/21 14:35
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FunderInfo {


	private String funderId;

	private String funderName;

	public static FunderInfo build(String funderId, String funderName) {
		return new FunderInfo(funderId, funderName);
	}

}
