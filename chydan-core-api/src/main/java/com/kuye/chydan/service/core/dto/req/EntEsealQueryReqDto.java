package com.kuye.chydan.service.core.dto.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Description: 注册企业用户并申请证书 dto
 * @Auther: ali.lv
 * @create: 2022/03/28
 */
@Data
@ApiModel
public class EntEsealQueryReqDto  {

	@ApiModelProperty("用户类型")
	private String userType;

	@ApiModelProperty("用户编号")
	private String userId;

	@ApiModelProperty("通道编号")
	private String galleryId;

	@ApiModelProperty("收款id")
	private String outUserId;

}
