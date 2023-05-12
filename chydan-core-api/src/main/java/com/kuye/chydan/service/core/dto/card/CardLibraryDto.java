package com.kuye.chydan.service.core.dto.card;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Description:
 * User: li.xiang
 * Date:2023/5/12 13:46
 */
@Data
public class CardLibraryDto {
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
	 * 卡片信息
	 */
	@ApiModelProperty(value="卡片信息")
	private Object cardInfo;

	/**
	 * 内容库编号
	 */
	@ApiModelProperty(value="内容库编号")
	private Long contentLibraryId;

	/**
	 * 内容库名称
	 */
	@ApiModelProperty(value="内容库名称")
	private String contentLibraryName;

	/**
	 * 内容库类型 LOCAL-本地 API-接口
	 */
	@ApiModelProperty(value="内容库类型 LOCAL-本地 API-接口")
	private String contentObtainType;

	/**
	 * 查询链接
	 */
	@ApiModelProperty(value="查询链接")
	private String queryUrl;

}
