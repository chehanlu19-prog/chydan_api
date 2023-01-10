package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author ali.lv
 * @version 1.0
 * @desc
 * @date 2023/01/09 16:55
 */
@Data
public class MonitorReqDto {

	@ApiModelProperty("起始时间")
	private LocalDateTime startTime;

	@ApiModelProperty("结束时间")
	private LocalDateTime endTime;

	@ApiModelProperty("业务类型")
	private List<String> bizType;

	@ApiModelProperty("路由方式")
	private String routeMeth;

	@ApiModelProperty("接收方类型")
	private String receiverType;

	@ApiModelProperty("发送状态")
	private String result; //1-成功 2-失败

}
