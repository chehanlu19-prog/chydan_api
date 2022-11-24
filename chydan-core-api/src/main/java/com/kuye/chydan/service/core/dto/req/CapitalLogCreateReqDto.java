package com.kuye.chydan.service.core.dto.req;


import com.kuye.chydan.common.core.dto.v2.Validate;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Description:支付通道流水表dto
 * @Auther: li.xiang
 * @create: 2021/11/30
 */
@Data
@ApiModel
public class CapitalLogCreateReqDto implements Validate {

	@ApiModelProperty("流水号")
	private String tradeNo;

	@ApiModelProperty(value="订单类别 00-支付、01-退款、02-充值、03-提现、04分账、05放款")
	private String tradeType;

	@ApiModelProperty("付款方编号")
	private String  payerAcctNo;

	@ApiModelProperty("付款方户名")
	private String  payerName;

	@ApiModelProperty("收款方名称")
	private String  payeeName;

	@ApiModelProperty("收款方编号")
	private String  payeeAcctNo;

	private String  userId;

	private String  userType;

	@ApiModelProperty("交易金额")
	private BigDecimal amount;



	@Override
	public void validateParam() {

	}
}
