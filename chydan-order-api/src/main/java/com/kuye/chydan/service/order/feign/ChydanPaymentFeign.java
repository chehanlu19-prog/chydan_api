package com.kuye.chydan.service.order.feign;

import com.alibaba.fastjson.JSONObject;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.order.dto.payment.PaymentInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author hanlu.che
 * @date 2022/9/6 9:42
 */
@Component
@FeignClient(value = "chydan-order-biz", contextId = "chydan-trans")
public interface ChydanPaymentFeign {

	/**
	 * 首款微信支付
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/api/payment/firstpay/wx")
	SingleResponse<JSONObject> firstPayWX(@RequestBody PaymentInfo reqDto);

	/**
	 * 全款微信支付
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/api/payment/fullpay/wx")
	SingleResponse<JSONObject> fullPayWX(@RequestBody PaymentInfo reqDto);


	/**
	 * 还款微信支付
	 *
	 * @param reqDto
	 * @return
	 */
	@PostMapping("/api/payment/repayment/wx")
	SingleResponse<JSONObject> repaymentWX(@RequestBody PaymentInfo reqDto);

}
