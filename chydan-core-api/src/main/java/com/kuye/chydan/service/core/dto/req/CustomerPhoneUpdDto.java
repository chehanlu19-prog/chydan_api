package com.kuye.chydan.service.core.dto.req;


import com.kuye.chydan.common.core.annotation.MaxLength;
import com.kuye.chydan.common.core.annotation.NotContainChinese;
import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.dto.v2.Validate;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @description: 查询客户信息Dto
 * @author: jiaB.Jin
 * @create: 2021-11-22 11:20
 **/
@Data
@ApiModel(value = "客户修改手机号Dto")
public class CustomerPhoneUpdDto implements Serializable, Validate {

    @ApiModelProperty(value = "客户号", required = true)
	@NotNull
	@MaxLength(value = 64)
	@NotContainChinese
    private String customerId;

    @NotNull
    @MaxLength(value = 11)
    @ApiModelProperty(value = "手机号码",required = true)
    private String phoneNumber;

    @NotNull
    @ApiModelProperty(value = "人脸信息",required = true)
    private String faceInfo;

    @Override
    public void validateParam() {
		ParamValidateUtils.validate(this);
    }
}
