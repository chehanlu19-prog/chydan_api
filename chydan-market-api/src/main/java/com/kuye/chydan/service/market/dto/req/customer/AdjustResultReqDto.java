package com.kuye.chydan.service.market.dto.req.customer;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * @Description
 *   @Author lvzhen
 *   @Date 2023/02/21 17:32:27
 *  @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdjustResultReqDto {

   private String orderId;

   private String status;
}
