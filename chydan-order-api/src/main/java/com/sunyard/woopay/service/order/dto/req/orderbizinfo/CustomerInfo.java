package com.sunyard.woopay.service.order.dto.req.orderbizinfo;

import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 13:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerInfo  {

	private String customerId;
	private JSONObject userRemark;

}
