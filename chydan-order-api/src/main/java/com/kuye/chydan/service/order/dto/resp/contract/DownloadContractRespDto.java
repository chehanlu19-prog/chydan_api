package com.kuye.chydan.service.order.dto.resp.contract;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @version 1.0
 * @desc 小程序合同下载响应
 * @date 2022/9/5 13:48
 */
@Data
@NoArgsConstructor
@ApiModel("小程序合同下载响应")
public class DownloadContractRespDto {


	/**
	 * 桶名
	 */
	@ApiModelProperty(value = "桶名")
	private String tsBucketName;

	/**
	 * 合同名称
	 */
	@ApiModelProperty(value = "分期合同名称")
	private String tsContractFileName;
}
