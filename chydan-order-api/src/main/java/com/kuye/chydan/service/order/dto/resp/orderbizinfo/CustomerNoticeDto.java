package com.kuye.chydan.service.order.dto.resp.orderbizinfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

 /**
  * @Description 
  *   @Author lvzhen
  *   @Date 2022/10/27 11:08:27
  *  @version 1.0
  */
@Data
public class CustomerNoticeDto {

    /**
     * 客户编号
     */
    @ApiModelProperty(value="客户编号")
    private String customerId;

    /**
     * 客户名称
     */
    @ApiModelProperty(value="客户名称")
    private String customerName;
}
