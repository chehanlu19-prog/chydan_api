package com.sunyard.woopay.service.order.dto.resp.orderbizinfo;

import lombok.Builder;
import lombok.Getter;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/15 17:41
 */
@Getter
@Builder
public class GoodInfo  {

	private String goodName;
	private String quantity;
	private String goodPrice;
	private String mrchntName;
	private String goodImage;
	private String goodDesc;

}
