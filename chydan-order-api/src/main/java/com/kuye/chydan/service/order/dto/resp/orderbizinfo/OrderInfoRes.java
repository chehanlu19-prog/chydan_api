package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import lombok.Data;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/16 14:42
 */
@Data
public class OrderInfoRes {

	private String appId;
	private String orderId;
	private String outOrderId;
	private String merchantId;
	private String merchantName;
	private String galleryId;
	private String defaultQuota;
	private String usableQuota;
	private String canStage;
	private String msg;
	private String orderAmt;

}
