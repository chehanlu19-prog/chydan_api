package com.kuye.chydan.service.core.dto.partner;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description:
 * User: li.xiang
 * Date:2023/8/17 15:37
 */
@Data
public class PartnerQueryResp {

	/**
	 * 合作方编号
	 */
	@ApiModelProperty(value="合作方编号")
	private String partnerId;
	/**
	 * 合作方名称
	 */
	@ApiModelProperty(value="合作方名称")
	private String partnerName;
	/**
	 * 联系人姓名
	 */
	@ApiModelProperty(value="联系人姓名")
	private String contactPerson;
	/**
	 * 联系人手机号
	 */
	@ApiModelProperty(value="联系人手机号")
	private String contactPhone;
	/**
	 * 授权码
	 */
	@ApiModelProperty(value="授权码")
	private String authCode;

	/**
	 * 授权状态
	 */
	@ApiModelProperty(value="授权状态")
	private String authCodeStatus;

	/**
	 * 状态
	 */
	@ApiModelProperty(value="状态")
	private String status;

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
	 * 更新时间
	 */
	@ApiModelProperty(value="更新时间")
	private LocalDateTime updatedTime;
}
