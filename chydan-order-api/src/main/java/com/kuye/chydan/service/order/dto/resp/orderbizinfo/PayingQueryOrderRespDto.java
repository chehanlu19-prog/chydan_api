package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import com.kuye.chydan.service.order.dto.common.GoodInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author taoye
 * @version 1.0
 * @desc 用户订单列表查询
 * @date 2022/8/18 12:17
 */
@Data
@NoArgsConstructor
public class PayingQueryOrderRespDto {

	private List<OrderInfoList> orderInfos;


	@NoArgsConstructor
	@Data
	public static class OrderInfoList {

		private String orderId;
		private String orderType;

		@ApiModelProperty("产品码 线上支付,线下扫码")
		private String productCode;

		private String customerId;
		private String customerName;
		private BigDecimal orderSumAmt;
		private String orderStatus;
		private String merchantId;
		private String subject;
		private List<GoodInfo> goodInfoList;
		@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
		private LocalDateTime planRepayDate;
		private BigDecimal waitRepayAmt;
		private Integer waitPeriod;
		private Integer overdueDay;

	}
}
