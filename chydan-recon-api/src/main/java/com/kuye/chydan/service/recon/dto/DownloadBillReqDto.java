package com.kuye.chydan.service.recon.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * @Description 对账单下载
 * @Author : diao.w
 * @Date : 2022/03/21 10:04
 * @Version : 1.0
 */
@Data
@ApiModel(value = "对账单下载请求业务参数")
public class DownloadBillReqDto {

	/**
	 * 商户号
	 */
	@ApiModelProperty(value="商户号")
	private String organId;

	/**
	 * 账单类型
	 * 01-日账单
	 * 02-月账单
	 */
	@ApiModelProperty(value="账单类型")
	private String fileType;

	/**
	 * 对账单日期
	 */
	@ApiModelProperty(value="对账单日期")
	private String billDate;


}
