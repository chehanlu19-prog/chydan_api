package com.kuye.chydan.service.core.dto.req;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author jiy.fang
 * @description
 * @date 2021/12/8 16:11
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "通道编号查询")
public class AcqRuleQueryDto {

    private String merchantId;

    public static AcqRuleQueryDto build(String merchantId) {
        return new AcqRuleQueryDto(merchantId);
    }
}
