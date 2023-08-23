package com.kuye.chydan.service.core.dto.organ;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description:
 * User: li.xiang
 * Date:2023/8/21 9:17
 */
@Data
public class MerchantDetailsRespDto {
	/**
	 * 商户编号
	 */
	@ApiModelProperty(value="商户编号")
	private String merchantId;

	/**
	 * 合作方编号
	 */
	@ApiModelProperty(value="合作方编号")
	private String partnerId;

	/**
	 * 企业类型
	 */
	@ApiModelProperty(value="企业类型")
	private String entType;

	/**
	 * 商户名称
	 */
	@ApiModelProperty(value="商户名称")
	private String merchantName;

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
	 * 卡片编号
	 */
	@ApiModelProperty(value="卡片编号")
	private Long cardId;

	/**
	 * 内容库编号
	 */
	@ApiModelProperty(value="内容库编号")
	private Long contentLibraryId;

	/**
	 * 静态二维码背景图url
	 */
	@ApiModelProperty(value="静态二维码背景图url")
	private String staticCodeUrl;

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
