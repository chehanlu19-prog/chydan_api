package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @description:企业信息
 * @author: ali.lv
 * @create: 2022/11/17 10:59
 **/
@Data
@ApiModel(value = "企业信息查询")
public class EnterpriseInfoResp {

	/**
	 * 企业名称
	 */
	@ApiModelProperty(value="企业名称")
	private String entName;

	/**
	 * 统一社会信用代码
	 */
	@ApiModelProperty(value="统一社会信用代码")
	private String uscc;

	/**
	 * 营业执照起始日期
	 */
	@ApiModelProperty(value="营业执照起始日期")
	private String opFrom;

	/**
	 * 营业执照终止日期
	 */
	@ApiModelProperty(value="营业执照终止日期")
	private String opTo;

	/**
	 * 经营地址
	 */
	@ApiModelProperty(value="经营地址")
	private String opLoc;

	/**
	 * 企业规模
	 */
	@ApiModelProperty(value="企业规模")
	private String entSize;

	/**
	 * 注册资金
	 */
	@ApiModelProperty(value="注册资金")
	private String regFund;

	/**
	 * 注册币种
	 */
	@ApiModelProperty(value="注册币种")
	private String regFundCurrency;

	/**
	 * 企业类型
	 */
	@ApiModelProperty(value="企业类型")
	private String unitType;

	/**
	 * 经营范围
	 */
	@ApiModelProperty(value="经营范围")
	private String opScope;

	/**
	 * 登记时间
	 */
	@ApiModelProperty(value="登记时间")
	private String regDate;

	/**
	 * 登记机关
	 */
	@ApiModelProperty(value="登记机关")
	private String regOrg;

	/**
	 * 登记机关名称
	 */
	@ApiModelProperty(value="登记机关名称")
	private String regName;

	/**
	 * 行业代码
	 */
	@ApiModelProperty(value="行业代码")
	private String industryCategory;

	/**
	 * 通用行业代码
	 */
	@ApiModelProperty(value="通用行业代码")
	private String industry;

	/**
	 * 法人
	 */
	@ApiModelProperty(value="法人")
	private String legalPerson;

	/**
	 * 法人证件起始日期
	 */
	@ApiModelProperty(value="法人证件起始日期")
	private String legalStartDate;

	/**
	 * 法人证件终止日期
	 */
	@ApiModelProperty(value="法人证件终止日期")
	private String legalEndDate;

	/**
	 * 法人证件类型
	 */
	@ApiModelProperty(value="法人证件类型")
	private String legalIdType;

	/**
	 * 法人证件号码
	 */
	@ApiModelProperty(value="法人证件号码")
	private String legalIdNo;

	/**
	 * 法人手机号
	 */
	@ApiModelProperty(value="法人手机号")
	private String legalPhone;

	/**
	 * 法人证件国徽面
	 */
	@ApiModelProperty(value="法人证件国徽面")
	private String legalNationalImg;

	/**
	 * 法人证件人像面
	 */
	@ApiModelProperty(value="法人证件人像面")
	private String legalHeadImg;

	/**
	 * 营业执照
	 */
	@ApiModelProperty(value="营业执照")
	private String businessLicense;
}
