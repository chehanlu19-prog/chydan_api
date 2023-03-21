package com.kuye.chydan.service.market.dto.req.settle;

import lombok.Data;

import java.math.BigDecimal;

/**
 * Description:通知的明细数据
 * User: li.xiang
 * Date:2023/2/23 10:08
 */
@Data
public class BalancesBackDto {

	/**
	 * 客户唯一订单号
	 */
	private String order_random_code;
	/**
	 * 结算单流水号
	 */
	private String settlement_code;
	/**
	 * 订单状态码
	 */
	private int status;
	/**
	 * 服务费
	 */
	private BigDecimal service_amount;
	/**
	 * 经营服务费
	 */
	private BigDecimal settle_amount;
	/**
	 * 合计金额
	 */
	private BigDecimal total_money;
	/**
	 * 错误码
	 */
	private String verification_error_code;
	/**
	 * 结算单是否校验成功 (true-校验成功，false-校验失败)
	 */
	private Boolean is_verification;
	/**
	 * 打款失败原因
	 */
	private String fail_reason;
	/**
	 * 是否挂单(true-挂单)
	 */
	private Boolean hangup_flag;
	/**
	 * 本月剩余免增值税金额(挂单时有值，否则为0)
	 */
	private BigDecimal surplus_money;
	/**
	 * 挂单原因
	 */
	private String hangup_msg;
	/**
	 * 挂单时间
	 */
	private String hangup_begintime;
	/**
	 * 账单号
	 */
	private String account_num;
	/**
	 * 项目制编号(未开通项目制商户无需关注)
	 */
	private String project_code;
	/**
	 * 支付时间(扣除商户余额时间)
	 */
	private String pay_time;
	/**
	 * 处理结果时间(打款成功或失败)
	 */
	private String handle_time;
	/**
	 * 认证失败原因
	 */
	private String check_error_info;

}
