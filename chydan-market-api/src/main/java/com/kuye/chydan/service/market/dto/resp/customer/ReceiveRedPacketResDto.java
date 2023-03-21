package com.kuye.chydan.service.market.dto.resp.customer;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @version 1.0
 * @Description
 * @Author lvzhen
 * @Date 2023/02/20 14:00:02
 */
@Data
public class ReceiveRedPacketResDto {


	private String marketingName;

	private BigDecimal discountAmt;

	private String isNew;

	private String backImage;

	private String useThreshold;

}
