package com.kuye.chydan.service.order.dto.req.orderbizinfo;

import lombok.Data;
import lombok.NoArgsConstructor;

 /**
  * @Description 
  *   @Author lvzhen
  *   @Date 2023/07/24 15:28:17
  *  @version 1.0
  */
@Data
@NoArgsConstructor
public class OrderPayCancelReqDto {
	
    private String orderId;


    private String customerId;
}
