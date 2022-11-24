package com.kuye.chydan.service.core.dto.account;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc 资方绑定银行账户查询
 * @date 2022/7/28 10:28
 */
@Data
@ApiModel(value = "资方绑定银行账户查询DTO")
public class BankAcctFunderReqDto {


	/**
	 * "M-商户
	 * P-平台
	 * F-资方
	 * I-个人"
	 */
	@ApiModelProperty(value="所属源类型")
	private String blngSrcTp;

	@ApiModelProperty(value="所属源id")
	private String blngSrcId;

	@ApiModelProperty(value="通道id")
	private String galleryId;


}
