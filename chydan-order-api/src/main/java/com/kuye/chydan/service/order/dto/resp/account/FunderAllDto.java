package com.kuye.chydan.service.order.dto.resp.account;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author hanlu.che
 * @date 2023/5/29 21:05
 */

@Data
public class FunderAllDto {

	private String funderId;

	private String funderName;

	/**
	 * 签名类型
	 */
	private String signType;

	/**
	 * 加密类型
	 */
	private String encryptType;

	/**
	 * 秘钥
	 */
	private String key;

	/**
	 * 出资比例
	 */
	private BigDecimal depositRatio;

	/**
	 * 息费费率
	 */
	private BigDecimal interestRatio;

	private String label;
}
