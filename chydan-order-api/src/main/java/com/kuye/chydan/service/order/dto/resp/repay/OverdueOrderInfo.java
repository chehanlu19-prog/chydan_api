package com.kuye.chydan.service.order.dto.resp.repay;

import com.kuye.chydan.service.order.dto.common.GoodInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/25 15:17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OverdueOrderInfo {

	private String orderId;
	private String paySumAmt;
	private String repayStatus;
	private String merchantId;
	private String merchantName;
	private String merchantLogo;
	private String waitRepayAmt;
	private String subject;
	private String canStage;
	private OverduePayInfo payInfoList;
	private List<GoodInfo> goodInfos;
}
