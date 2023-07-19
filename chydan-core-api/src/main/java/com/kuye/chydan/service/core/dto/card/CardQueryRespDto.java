package com.kuye.chydan.service.core.dto.card;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Description:卡片信息
 * User: li.xiang
 * Date:2023/5/9 15:30
 */
@Data
public class CardQueryRespDto {

	/**
	 * 卡片编号
	 */
	@ApiModelProperty(value="卡片编号")
	private Long cardId;

	/**
	 * 卡片名称
	 */
	@ApiModelProperty(value="卡片名称")
	private String cardName;

	/**
	 * logo路径
	 */
	@ApiModelProperty(value="logo路径")
	private String logoUrl;

	/**
	 * 渐变色
	 */
	@ApiModelProperty(value="渐变色")
	private String gradient;

	/**
	 * 卡片信息
	 */
	@ApiModelProperty(value="卡片信息")
	private Object cardInfo;

	/**
	 * 创建人
	 */
	@ApiModelProperty(value="创建人")
	private String createBy;

	/**
	 * 更新人
	 */
	@ApiModelProperty(value="更新人")
	private String updateBy;

	/**
	 * 备注
	 */
	@ApiModelProperty(value="备注")
	private String remark;

	/**
	 * 删除标志
	 */
	@ApiModelProperty(value="删除标志")
	private String deletedFlag;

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
