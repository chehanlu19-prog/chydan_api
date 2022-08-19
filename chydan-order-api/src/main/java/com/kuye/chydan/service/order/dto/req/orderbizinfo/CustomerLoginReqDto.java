package com.kuye.chydan.service.order.dto.req.orderbizinfo;



import lombok.Data;

/**
 * @version 1.0
 * @Description 用户登录信息
 * @Author: lvzhen
 * @Date: 2022/6/13 13:52
 */

@Data
public class CustomerLoginReqDto  {

	private String outOrderId;


	private String customerId;

	private String customerName;

	private String phoneNumber;

	private String unionId;


	private String openId;

	private DevcInfo devcInfo;

	private LoginInfo loginInfo;

}
