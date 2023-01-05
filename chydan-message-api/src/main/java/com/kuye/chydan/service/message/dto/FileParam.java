package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author ali.lv
 * @description: 文件相关参数
 * @date 2023-01-04 13:52:09
 * @Version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "文件相关参数")
public class FileParam implements Serializable{

	@ApiModelProperty(value="文件名称")
	private String fileName;

	@ApiModelProperty(value="文件桶名")
	private String bucketName;
}
