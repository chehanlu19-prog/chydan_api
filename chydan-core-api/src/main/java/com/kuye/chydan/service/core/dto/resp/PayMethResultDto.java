package com.kuye.chydan.service.core.dto.resp;


import com.kuye.chydan.common.core.dto.v2.ApiRespContentDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @description: 支付方式结果Dto
 * @author: jiaB.Jin
 * @create: 2021-11-22 15:18
 **/
@Data
@ApiModel(value = "支付方式结果Dto")
public class PayMethResultDto extends ApiRespContentDto implements Serializable {

	@ApiModelProperty(value = "支付方式列表")
	List<CorePayMethInfo> payMethList;

}
