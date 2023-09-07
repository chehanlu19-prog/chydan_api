package com.kuye.chydan.service.core.dto;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ali.lv
 * @description
 * @date 2023-08-30 15:03
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MchIntentionCollectReq implements ApiReqContentDto {

	@NotNull
    @ApiModelProperty(value="品牌名称")
    private String brandName;

	@NotNull
    @ApiModelProperty(value="公司名称")
    private String companyName;

	@NotNull
	@ApiModelProperty(value="联系人姓名")
	private String contactName;

	@NotNull
	@ApiModelProperty(value="联系方式")
	private String contactPhone;

	@ApiModelProperty(value="职位")
	private String position;

	@ApiModelProperty(value="公司介绍")
	private String companyProfile;

    @Override
    public void validateParam() {
        ParamValidateUtils.validate(this);
    }
}
