package com.kuye.chydan.service.core.dto.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 查询支付方式名称
 * @author: ali.lv
 * @create: 2021-11-22 14:34
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "查询支付方式名称")
public class PayMethQueryReqDto {

    @ApiModelProperty(value = "支付方式编号",required = true)
    private String payMethId;

	public static PayMethQueryReqDto build(String payMethId) {
		return new PayMethQueryReqDto(payMethId);
	}
}
