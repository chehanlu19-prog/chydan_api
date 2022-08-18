package com.kuye.chydan.service.order.dto.resp.query;

import com.kuye.chydan.service.order.dto.resp.orderbizinfo.OrderInfo;
import lombok.Data;

import java.util.List;

/**
 * @author taoye
 * @version 1.0
 * @desc 用户订单列表查询
 * @date 2022/8/18 12:17
 */
@Data
public class PayingQueryOrderRespDto {

	private List<OrderInfo> orderInfos;
}
