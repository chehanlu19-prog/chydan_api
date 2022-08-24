package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.service.order.dto.common.GoodInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 13:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QueryOrderInfoReqDto {

	private String orderId;
	private String outOrderId;

}
