package com.kuye.chydan.service.core.dto.req;

import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import lombok.Data;

/**
 * @author Nemo
 * @description TODO
 * @createTime 2021/12/5 11:35
 */
@Data
public class TokenApplyReqContent implements ApiReqContentDto {

    // 单位分钟
    private String overTime;

    @Override
    public void validateParam() {

    }
}
