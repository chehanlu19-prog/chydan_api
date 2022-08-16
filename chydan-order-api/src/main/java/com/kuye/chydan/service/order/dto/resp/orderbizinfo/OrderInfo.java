package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import com.kuye.chydan.service.order.dto.common.GoodInfo;
import lombok.Data;

import java.util.List;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 14:42
 */
@Data
public class OrderInfo {

	private String orderId;
	private String orderType;
	private String customerId;
	private String customerName;
	private String orderSumAmt;
	private String orderStatus;
	private String merchantId;
	private String subject;
	private List<GoodInfo> goodInfoList;
	private String planRepayDate;
	private String waitRepayAmt;
	private String waitPeriod;
	private String overdueDay;

}
