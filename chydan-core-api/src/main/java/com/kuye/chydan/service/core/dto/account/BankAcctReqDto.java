//package com.kuye.chydan.service.core.dto.account;
//
//import com.kuye.chydan.common.core.annotation.NotNull;
//
//import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
//import com.kuye.chydan.common.core.util.ParamValidateUtils;
//import io.swagger.annotations.ApiModelProperty;
//import lombok.Data;
//
///**
// * @author taoye
// * @version 1.0
// * @desc
// * @date 2022/7/28 9:58
// */
//@Data
//public class BankAcctReqDto implements ApiReqContentDto {
//
//
//	@NotNull
//	@ApiModelProperty(value = "支付通道编号")
//	private String galleryId;
//
//	private String organId;
//
//	private String organType;
//
//	@Override
//	public void validateParam() {
//		ParamValidateUtils.validate(this);
//	}
//}
