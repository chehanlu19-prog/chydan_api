package com.kuye.chydan.service.core.dto.req;

import com.kuye.chydan.common.core.dto.v2.ApiReqContentDto;
import lombok.Data;

/**
 * @author taoye
 * @version 1.0
 * @desc
 * @date 2022/7/27 17:47
 */
@Data
public class QueryFunderReqDto  {

	private String outOrderId;

	private String funderId;

	private String organType;

}
