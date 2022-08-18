package com.kuye.chydan.service.order.dto.req.query;

import com.kuye.chydan.common.core.annotation.IsInteger;
import com.kuye.chydan.common.core.annotation.NotContainSpecialChar;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc 用户订单列表查询
 * @date 2022/8/18 12:15
 */
@Data
public class PayingQueryOrderReqDto {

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
