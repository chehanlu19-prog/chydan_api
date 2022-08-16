package com.sunyard.woopay.service.order.dto.resp.orderbizinfo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @version 1.0
 * @Description 用户登录信息
 * @Author: lvzhen
 * @Date: 2022/6/13 13:52
 */

@Data
@ApiModel(value = "用户登录信息响应")
public class QueryPagingOrderRes {

	private List<OrderInfo> orderInfos;


}
