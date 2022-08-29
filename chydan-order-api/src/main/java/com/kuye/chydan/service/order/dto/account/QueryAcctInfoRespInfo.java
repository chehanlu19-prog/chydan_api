package com.kuye.chydan.service.order.dto.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author hwx
 * @version 1.0
 * @desc
 * @date 2022/8/29 09:46
 */
@Data
public class QueryAcctInfoRespInfo {

	/**
	 * 账户号
	 */
	@ApiModelProperty(value="账户号")
	private String acctNo;

	/**
	 * 通道编号
	 */
	@ApiModelProperty(value = "通道编号")
	private String galleryId;

	/**
	 * 通道编号
	 */
	@ApiModelProperty(value = "通道编号")
	private String galleryName;

	/**
	 * 所属源类型
	 */
	@ApiModelProperty(value = "所属源类型")
	private String blngSrcTp;

	/**
	 * 所属源编号
	 */
	@ApiModelProperty(value = "所属源编号")
	private String blngSrcId;

	/**
	 * 外部通道用户号
	 */
	@ApiModelProperty(value = "外部通道用户号")
	private String outUserId;

	/**
	 * 币种
	 */
	@ApiModelProperty(value = "币种")
	private String currency;

	/**
	 * 账户状态
	 */
	@ApiModelProperty(value = "账户状态")
	private String status;

	/**
	 * 创建时间
	 */
	@ApiModelProperty(value = "创建时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createdTime;

	/**
	 * 通道序号
	 */
	@ApiModelProperty(value = "通道序号")
	private String gallerySeqNo;

}
