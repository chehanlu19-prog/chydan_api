package com.kuye.chydan.service.order.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @description:
 * @author: ali.lv
 * @create: 2021/12/9 2:14 下午
 **/
@Data
public class RepayMsgSendRespDto {

	/**
	 * 应发条数
	 */
	@ApiModelProperty(value="应发条数")
	private List<MsgSendListDto> msgSendList;

	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class MsgSendListDto {
		/**
		 * 应发条数
		 */
		@ApiModelProperty(value="应发条数")
		private Integer shouldMsgSendNum;

		/**
		 * 微信订阅应发条数
		 */
		@ApiModelProperty(value="订阅应发条数")
		private Integer shouldWechatSendNum;

		/**
		 * 支付宝订阅应发条数
		 */
		@ApiModelProperty(value="支付宝订阅应发条数")
		private Integer shouldAlipaySendNum;

		/**
		 * 发送短信成功条数
		 */
		@ApiModelProperty(value="发送短信成功条数")
		private Integer sendMsgSuccNum;

		/**
		 * 发送微信成功条数
		 */
		@ApiModelProperty(value="发送微信成功条数")
		private Integer sendWechatSuccNum;

		/**
		 * 发送支付宝成功条数
		 */
		@ApiModelProperty(value="发送支付宝成功条数")
		private Integer sendAlipaySuccNum;

		/**
		 * 发送短信失败条数
		 */
		@ApiModelProperty(value="发送短信失败条数")
		private Integer sendMsgFailNum;

		/**
		 * 发送微信失败条数
		 */
		@ApiModelProperty(value="发送微信失败条数")
		private Integer sendWechatFailNum;

		/**
		 * 发送支付宝失败条数
		 */
		@ApiModelProperty(value="发送支付宝失败条数")
		private Integer sendAlipayFailNum;

		/**
		 * 发送短信失败手机号
		 */
		@ApiModelProperty(value="发送短信失败手机号")
		private String sendMsgFailPhone;

		/**
		 * 发送类型
		 */
		@ApiModelProperty(value="发送类型")
		private String sendType;
	}

}
