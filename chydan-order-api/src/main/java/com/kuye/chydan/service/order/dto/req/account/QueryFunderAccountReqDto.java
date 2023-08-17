package com.kuye.chydan.service.order.dto.req.account;

import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * @Description 资金方账户信息查询请求业务参数
 * @Author : zyf
 * @Date : 2021/12/10 16:52
 * @Version : 1.0
 */
@Data
@ApiModel(value = "资金方账户信息查询请求业务参数")
public class QueryFunderAccountReqDto implements ApiReqContentDto {

	/**
	 * 所属源类型
	 */
	@ApiModelProperty(value="所属源类型")
	private String blngSrcTp;

	/**
	 * 所属源编号
	 */
	@ApiModelProperty(value="所属源编号")
	private String blngSrcId;

	/**
	 * 保留字段
	 */
	@ApiModelProperty(value="保留字段")
	private String reserved;

	@Override
	public void validateParam() {
		ParamValidateUtils.validate(this);
	}

}
