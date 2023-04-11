package com.kuye.chydan.service.message.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Map;

/**
 * @author ali.lv
 * @description: 任务参数
 * @date 2023-01-04 13:44:21
 * @Version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "任务参数")
public class EventReqParam implements Serializable {

	@ApiModelProperty(value="接收方")
	private String receiver;

	@ApiModelProperty(value="事件内容, 限定为JSON格式")
	private String eventContent;

	@ApiModelProperty(value="模板参数")
	private Map<String,Object> templateParam;

	@ApiModelProperty(value="文件相关参数")
	private FileParam fileParam;
}
