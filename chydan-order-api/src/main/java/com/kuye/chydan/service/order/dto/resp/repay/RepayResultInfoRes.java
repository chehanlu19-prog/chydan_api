package com.kuye.chydan.service.order.dto.resp.repay;

import com.kuye.chydan.service.order.dto.common.DeferredPayInfo;
import com.kuye.chydan.service.order.dto.common.DiscountInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author ：ali.lv
 * @date ：Created in 2022/8/30 14:56
 * @description：还款订单信息dto
 * @modified By：
 * @version: 1.0
 */
@Data
public class RepayResultInfoRes {

    /**
     * 平台订单号
     */
    private String orderId;

    /**
     * 支付类型
     */
    private String bizType;

    /**
     * 订单来源
     */
    private String sourceType;

	/**
	 * 产品码
	 */
	private String productCode;

	/**
	 * 订单状态
	 */
	private String orderStatus;

	/**
	 * 订单标题
	 */
	private String subject;

	/**
	 * 优惠金额
	 */
	private String discountAmt;

    /**
     * 订单总金额
     */
    private String orderAmt;

	/**
	 * 用户已付金额
	 */
	private String paidAmt;

	/**
	 * 用户应付金额
	 */
	private String payableAmt;

    /**
     * 创建时间
     */
    private String createTime;

	/**
	 * 支付完成时间
	 */
	private String paidTime;

    /**
     * 跳转商家地址
     */
    private String returnUrl;

    /**
     * 分期付款信息
	 */
    private List<DeferredPayInfo> deferredPayInfo;

    /**
     * 营销调整信息
     */
    private List<DiscountInfo> discountInfo;

}
