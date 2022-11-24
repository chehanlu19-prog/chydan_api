package com.kuye.chydan.service.order.dto.req;

import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Description: 查询证书信息dto
 * @Auther: ali.lv
 * @create: 2022/03/29
 */
@Data
@ApiModel
public class CertInfoReqDto implements ApiReqContentDto {

	@ApiModelProperty("用户唯一标识")
	private String account;

	@ApiModelProperty("证书编号")
	private String certId;

	@Override
	public void validateParam() {

	}
}
