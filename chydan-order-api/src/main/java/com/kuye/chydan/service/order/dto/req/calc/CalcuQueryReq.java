package com.kuye.chydan.service.order.dto.req.calc;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.constant.enums.CalcFeeType;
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
public class CalcuQueryReq {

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
}
