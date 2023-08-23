package com.kuye.chydan.service.core.dto.organ;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Description:
 * User: li.xiang
 * Date:2023/8/21 9:17
 */
@Data
public class FunderDetailsRespDto {
	/**
	 * 资方编号
	 */
	@ApiModelProperty(value="资方编号")
	private String funderId;

	/**
	 * 资方名称
	 */
	@ApiModelProperty(value="资方名称")
	private String funderName;

	/**
	 * 企业类型
	 */
	@ApiModelProperty(value="企业类型")
	private String entType;

	/**
	 * 统一社会信用代码
	 */
	@ApiModelProperty(value="统一社会信用代码")
	private String uscc;

	/**
	 * 联系人
	 */
	@ApiModelProperty(value="联系人")
	private String contactPerson;

	/**
	 * contactPhone
	 */
	@ApiModelProperty(value="contactPhone")
	private String contactPhone;

	/**
	 * 状态
	 */
	@ApiModelProperty(value="状态")
	private String status;

	/**
	 * 开户状态
	 */
	@ApiModelProperty(value="开户状态")
	private String acctStatus;

	/**
	 * 保证金比例
	 */
	@ApiModelProperty(value="保证金比例")
	private BigDecimal depositRatio;

	/**
	 * 可用金额预警
	 */
	@ApiModelProperty(value="可用金额预警")
	private BigDecimal minUsableAmt;

	/**
	 * 资金充足率
	 */
	@ApiModelProperty(value="资金充足率")
	private BigDecimal fundAdequateRatio;

	/**
	 * 拓展信息
	 */
	@ApiModelProperty(value="拓展信息")
	private Object expandInfo;

	/**
	 * 删除标记
	 */
	@ApiModelProperty(value="删除标记")
	private String deletedFlag;

	/**
	 * 创建人
	 */
	@ApiModelProperty(value="创建人")
	private String createdBy;

	/**
	 * 更新人
	 */
	@ApiModelProperty(value="更新人")
	private String updatedBy;

	/**
	 * 创建时间
	 */
	@ApiModelProperty(value="创建时间")
	private LocalDateTime createdTime;

	/**
	 * 修改时间
	 */
	@ApiModelProperty(value="修改时间")
	private LocalDateTime updatedTime;
}
