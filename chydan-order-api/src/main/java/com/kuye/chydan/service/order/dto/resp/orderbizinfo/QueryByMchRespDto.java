package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

 /**
  * @Description 
  *   @Author lvzhen
  *   @Date 2022/10/27 10:53:02
  *  @version 1.0
  */
@Data
@NoArgsConstructor
@ApiModel("订单查询")
public class QueryByMchRespDto {


	@ApiModelProperty("订单号")
	private String orderId;

	@ApiModelProperty("外部订单号")
	private String outOrderId;

	 /**
	  * 用户信息
	  */
	 @ApiModelProperty("用户信息")
	 private CustomerNoticeDto customerInfo;

	 private MerchantNoticeDto merchantInfo;

	 private OrderNoticeDto orderInfo;

	 private String orderStatus;

	 private String createdTime;

	 private String paidTime;

	 private JSONObject extInfos;



}
