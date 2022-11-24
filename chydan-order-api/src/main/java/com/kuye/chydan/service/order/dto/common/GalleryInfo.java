package com.kuye.chydan.service.order.dto.common;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/4/21 14:35
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GalleryInfo {

	/**
	 * 通道编号
	 */
	@ApiModelProperty(value = "通道编号")
	private String galleryId;

	/**
	 * 通道名称
	 */
	@ApiModelProperty(value = "通道名称")
	private String galleryName;

	public static GalleryInfo build(String galleryId, String galleryName) {
		return new GalleryInfo(galleryId, galleryName);
	}

}
