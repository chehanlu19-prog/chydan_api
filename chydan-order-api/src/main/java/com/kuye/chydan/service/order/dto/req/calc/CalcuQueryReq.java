package com.kuye.chydan.service.order.dto.req.calc;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.constant.enums.CalcFeeType;
import com.kuye.chydan.common.core.constant.enums.PayType;
import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description
 * @date 2023-08-30 10:24
 */
@ApiModel(value = "计费查询")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CalcuQueryReq implements ApiReqContentDto {

    /**
     * {@link com.kuye.chydan.common.core.constant.enums.OrganTypeEnum}
     */
    @ApiModelProperty(value = "机构类型 ",required = true)
    private String organType;

    @NotNull
    @ApiModelProperty(value = "机构编号",required = true)
    private String organId;

    /**
     * {@link CalcFeeType}
     */
    @NotNull
    @ApiModelProperty(value = "计费类型",required = true)
    private String type;

    /**
     * 查询通道费用需要传递
     * {@link PayType}
     */
    @ApiModelProperty(value = "支付方式编号")
    private String payType;

    /**
     * 查询通道费必填
     */

    @ApiModelProperty(value = "通道编号")
    private String galleryNo;

    /**
     * {@link com.kuye.chydan.common.core.constant.enums.ProductCodeEnum}
     */
    @ApiModelProperty(value = "产品码（原计费类目）")
    private String productCode;


    @Override
    public void validateParam() {
        ParamValidateUtils.validate(this);
    }

}
