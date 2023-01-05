package com.kuye.chydan.service.message.dto;

import com.kuye.chydan.common.core.annotation.NotNull;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author ali.lv
 * @description 消息通知
 * @createTime 2023/01/04 10:14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "消息通知请求DTO")
public class MessageSendNotifyRequestDto implements Serializable {

	/**
	 * 路由方式 HTTP SMS EMAIL WMP
	 */
	@NotNull
	@ApiModelProperty(value = "路由方式")
	private String routeMeth;

	/**
	 * 业务类型
	 */
	@NotNull
	@ApiModelProperty(value = "业务类型")
	private String transType;

	/**
	 * 接收方类型
	 */
	@NotNull
	@ApiModelProperty(value = "接收方类型")
	private String receiveType;

	/**
	 * 附加字段
	 */
	@ApiModelProperty(value = "附加字段")
	private String extraField;

	/**
	 * 用户编号
	 */
	@ApiModelProperty(value = "用户编号")
	private String userId;

	/**
	 * 业务订单号
	 */
	@ApiModelProperty(value = "业务订单号")
	private String bizOrderId;

	/**
	 * 任务参数
	 */
	@ApiModelProperty(value = "任务参数")
	private EventReqParam eventParam;

}
