package com.kuye.chydan.service.order.dto.resp.contract;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author taoye
 * @version 1.0
 * @desc 分期合同分页查询
 * @date 2022/8/25 15:47
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("分期合同分页查询")
public class QueryContractRespDto {

	/**
	 * 合同ID
	 */
	@ApiModelProperty(value = "合同ID")
	private String contractId;

	/**
	 * 合同名称
	 */
	@ApiModelProperty(value = "合同名称")
	private String contractName;

	/**
	 * 分期合同创建时间
	 */
	@ApiModelProperty(value = "分期合同创建时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createTime;
}
