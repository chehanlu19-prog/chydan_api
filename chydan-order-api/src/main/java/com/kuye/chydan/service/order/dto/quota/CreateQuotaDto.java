package com.kuye.chydan.service.order.dto.quota;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 生成额度信息
 * @author chydan
 */
@Data
public class CreateQuotaDto{

	/**
	 * 额度类型：00 - 平台额度  10 - 专用额度
	 */
	private String quotaType;

	/**
	 * 客户ID
	 */
	private String customerId;

	/**
	 * 客户名称
	 */
	private String customerName;

	/**
	 * 商户ID
	 */
	private String merchantId;

	/**
	 * 商户名称
	 */
	private String merchantName;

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
	 * 1- 删除0 - 未删除, default 0
	 */
	private String deletedFlag;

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

}
