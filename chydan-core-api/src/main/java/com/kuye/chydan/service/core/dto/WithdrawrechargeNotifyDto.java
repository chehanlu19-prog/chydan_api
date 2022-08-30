package com.kuye.chydan.service.core.dto;

import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description 充值/体现通知资方
 * @Author: lvzhen
 * @Date: 2022/7/27 9:59
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WithdrawrechargeNotifyDto implements ApiReqContentDto {

	@ApiModelProperty(value = "外部充值/提现订单号")
	private String outOrderId;
	@ApiModelProperty(value = "充值/提现订单号")
	private String orderId;
	@ApiModelProperty(value = "金额")
	private String amount;
	@ApiModelProperty(value = "通知类型")
	private String notifyType;
	@ApiModelProperty(value = "状态")
	private String status;
	@ApiModelProperty(value = "结果描述")
	private String respMsg;
	@ApiModelProperty(value = "创建时间")
	private String createdTime;
	@ApiModelProperty(value = "完成时间")
	private String compTime;

	@Override
	public void validateParam() {
		
	}
}
