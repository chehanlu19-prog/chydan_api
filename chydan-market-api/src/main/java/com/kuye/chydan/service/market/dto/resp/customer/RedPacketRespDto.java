package com.kuye.chydan.service.market.dto.resp.customer;

import lombok.Data;

import java.math.BigDecimal;

 /**
  * @Description  我的卷包查询
  *   @Author lvzhen
  *   @Date 2023/02/22 15:38:16
  *  @version 1.0
  */
@Data
public class RedPacketRespDto {


	private String redCouponId;
	private String marketingName;

	private BigDecimal discountAmt;

	private String receiveTime;
	private String expireTime;
	private String useDesc;
}