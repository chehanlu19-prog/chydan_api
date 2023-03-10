package com.kuye.chydan.service.market.dto.resp.customer;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @version 1.0
 * @Description 我的卷包查询
 * @Author lvzhen
 * @Date 2023/02/22 15:38:16
 */
@Data
public class FindRedPacketRespDto {

	private String redCouponId;
	private String marketingName;

	private BigDecimal discountAmt;

	private String receiveTime;
	private String effectTime;
	private String expireTime;
	private String useDesc;
	private String useThreshold;
	private String useRangeOption;
	private String useRangeValues;
	private String useOverlayOption;
	private String useOverlayValues;

}