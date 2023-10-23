package com.kuye.chydan.service.core.dto.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Description: 注册个人用户并申请证书 dto
 * @Auther: ali.lv
 * @create: 2022/03/28
 */
@Data
@ApiModel
public class CustEsealQueryReqDto  {

	@ApiModelProperty("客户号")
	private String customerId;

	@ApiModelProperty("商户名称")
	private String merchantName;

	@ApiModelProperty("订单来源")
	private String orderSource;

	private String downloadStatus;


}
