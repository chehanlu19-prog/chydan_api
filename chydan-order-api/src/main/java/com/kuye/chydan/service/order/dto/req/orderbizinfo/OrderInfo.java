package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.service.order.dto.common.GoodInfoList;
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
public class OrderInfo  {

	private String sourceType;
	private String sourceId;
	private String outOrderId;
	private String productCode;
	private String orderSource;
	private String orderType;
	private String subject;
	private String orderAmt;
	private String overTime;
	private String disableStg;
	private JSONObject extendParams;
	private List<GoodInfoList> goodInfo;
	private String mchMktAmt;
	private String mchOrderAmt;

}
