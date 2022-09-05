package com.kuye.chydan.service.order.dto.req.contract;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @version 1.0
 * @desc 小程序合同下载请求
 * @date 2022/9/5 13:52
 */
@Data
@NoArgsConstructor
@ApiModel("小程序合同下载请求")
public class DownloadContractReqDto {

	/**
	 * 订单id
	 */
	@ApiModelProperty(value = "订单id")
	private String orderId;


	/**
	 * 用户id
	 */
	@ApiModelProperty(value = "用户id")
	private String customerId;


	@ApiModelProperty("合同id")
	private String contractId;
}
