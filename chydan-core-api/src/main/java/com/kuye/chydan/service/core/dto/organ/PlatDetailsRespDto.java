package com.kuye.chydan.service.core.dto.organ;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description:
 * User: li.xiang
 * Date:2023/8/23 9:42
 */
@Data
public class PlatDetailsRespDto {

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
