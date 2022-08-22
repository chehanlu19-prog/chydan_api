package com.kuye.chydan.service.recon.dto;

import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.dto.v2.Validate;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;


/**
 * @Description 对账单下载
 * @Author : diao.w
 * @Date : 2022/03/21 10:04
 * @Version : 1.0
 */
@Data
@ApiModel(value = "对账单下载请求业务参数")
public class DownloadBillReqDto implements Serializable, Validate {

	/**
	 * 商户号
	 */
	@ApiModelProperty(value="商户号")
	private String organId;

	/**
	 * 账单类型
	 * 01-日账单
	 * 02-月账单
	 */
	@ApiModelProperty(value="账单类型")
	private String fileType;

	/**
	 * 对账单日期
	 */
	@ApiModelProperty(value="对账单日期")
	private String billDate;


	@Override
	public void validateParam() {
		//必输性校验
		//商户主体号
//		if(StringUtils.isEmpty(organId)){
//			throw new ParamValidateMissException(ParamValidateError.ORGAN_ID_NO_ERROR);
//		}
//		if(StringUtils.isEmpty(fileType)){
//			throw new ParamValidateMissException(ParamValidateError.FILE_TYPE_NO_ERROR);
//		}
//		//对账单日期
//		if( StringUtils.isEmpty(billDate)){
//			throw new ParamValidateMissException(ParamValidateError.BILL_DATE_NO_ERROR);
//		}
		//对账单日期（需根据账单类型判断不同的格式）
//		if(FileTypeEnum.DAY_BILL.getCode().equals(fileType) && (!DateUtils.isValidDate(this.billDate, DateUtils.FORMAT_YYYYMMDD))){
//			throw new ParamValidateIllegalException(ParamValidateError.DATE_ILL);
//		}
//		if(FileTypeEnum.MONTH_BILL.getCode().equals(fileType) && (!DateUtils.isValidDate(this.billDate, DateUtils.FORMAT_YYYYMM))){
//			throw new ParamValidateIllegalException(ParamValidateError.DATE_ILL);
//		}

	}

}
