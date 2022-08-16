package com.sunyard.woopay.service.order.dto.req.orderbizinfo;

import io.swagger.annotations.ApiModel;
import lombok.Data;


/**
 * @Description 支付订单分页查询
 * @Author : zyf
 * @Date : 2021/12/01 16:41
 * @Version : 1.0
 */
@Data
@ApiModel(value = "支付订单分页查询请求业务参数")
public class QueryPagingOrderReq {

	/**
	 * 用户id
	 */
	private String userId;

	/**
	 * 商户号
	 */

	private String merchantId;

	/**
	 * 查询类型
	 */

	private String queryType;

	/**
	 * 当前页数
	 */

	private int pageNo;

	/**
	 * 查询笔数
	 */

	private int pageSize;


}
