package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Description: 请求上上签dto
 * @Auther: ali.lv
 * @create: 2022/03/28
 */
@Data
@ApiModel
public class BestSignReqDto implements ApiReqContentDto {

	@NotNull
	@ApiModelProperty("请求Url")
	private String requestUrl;

	@NotNull
	@ApiModelProperty("请求报文")
	private JSONObject requestBody;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}
}
