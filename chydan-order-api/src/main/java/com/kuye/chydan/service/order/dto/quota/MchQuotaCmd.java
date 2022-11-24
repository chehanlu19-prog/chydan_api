package com.kuye.chydan.service.order.dto.quota;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 生成商户额度信息
 * @author chydan
 */
@Data
public class MchQuotaCmd {

	private Long id;

	/**
	 * 额度类型：平台额度  专用额度
	 */
	private String quotaType;

	/**
	 * 商户ID
	 */
	private String merchantId;

	/**
	 * 商户名称
	 */
	private String merchantName;

	/**
	 * 资方ID
	 */
	private String funderId;

	/**
	 * 资方名称
	 */
	private String funderName;

	/**
	 * 授信额度
	 */
	private BigDecimal creditQuota;

	/**
	 * 可用额度
	 */
	private BigDecimal usableQuota;

	/**
	 * 冻结额度
	 */
	private BigDecimal freezeQuota;

	/**
	 * 临时额度
	 */
	private BigDecimal tempQuota;

	/**
	 * 临时额度有效期
	 */
	private LocalDateTime tempQuotaExpiryDate;


	/**
	 * createdTime
	 */
	private LocalDateTime createdTime;

	/**
	 * updatedTime
	 */
	private LocalDateTime updatedTime;

	/**
	 * 授信状态
	 */
	private String creditStatus;

	/**
	 * createdTime
	 */
	private LocalDateTime startTime;

	/**
	 * updatedTime
	 */
	private LocalDateTime endTime;

}
