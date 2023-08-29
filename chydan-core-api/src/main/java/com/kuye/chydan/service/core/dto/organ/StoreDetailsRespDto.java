package com.kuye.chydan.service.core.dto.organ;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description:
 * User: ali.lv
 * Date:2023/8/21 9:17
 */
@Data
public class StoreDetailsRespDto {

	/**
	 * id
	 */
	@ApiModelProperty(value="id")
	private String id;

	/**
	 * 合作方编号
	 */
	@ApiModelProperty(value="合作方编号")
	private String partnerId;

	/**
	 * 机构编号
	 */
	@ApiModelProperty(value="机构编号")
	private String merchantId;

	/**
	 * 部门编号
	 */
	@ApiModelProperty(value="部门编号")
	private String deptId;

	/**
	 * 门店编号
	 */
	@ApiModelProperty(value="门店编号")
	private String storeId;

	/**
	 * 门店名称
	 */
	@ApiModelProperty(value="门店名称")
	private String storeName;

	/**
	 * 门店地址
	 */
	@ApiModelProperty(value="门店地址")
	private String storeAddr;

	/**
	 * 门店电话
	 */
	@ApiModelProperty(value="门店电话")
	private String storePhone;

	/**
	 * 门店联系人
	 */
	@ApiModelProperty(value="门店联系人")
	private String contactPerson;

	/**
	 * 门店联系人手机号
	 */
	@ApiModelProperty(value="门店联系人手机号")
	private String contactPersonPhone;

	/**
	 * 状态：NORMAL-正常 CLOSE-关闭
	 */
	@ApiModelProperty(value="状态：NORMAL-正常 CLOSE-关闭")
	private String status;

	/**
	 * 静态收款二维码id
	 */
	@ApiModelProperty(value="静态收款二维码id")
	private String staticCodeId;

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
