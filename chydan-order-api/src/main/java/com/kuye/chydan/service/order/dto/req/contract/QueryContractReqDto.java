package com.kuye.chydan.service.order.dto.req.contract;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @version 1.0
 * @desc 分期合同分页查询
 * @date 2022/8/25 15:43
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("分期合同分页查询")
public class QueryContractReqDto {

	@ApiModelProperty("用户id")
	private String customerId;

	@ApiModelProperty("当前页数")
	private Integer pageNo;

	@ApiModelProperty("每页条数")
	private Integer pageSize;
}
