package com.kuye.chydan.service.order.dto.resp.calc;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author taoye
 * @description
 * @date 2023-08-30 10:11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CalcCostRuleResp {


    /**
     * 计费信息列表
     */
    private List<CalcCostRuleDto> list;
}
