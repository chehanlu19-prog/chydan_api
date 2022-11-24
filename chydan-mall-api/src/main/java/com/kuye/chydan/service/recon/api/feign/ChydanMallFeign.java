package com.kuye.chydan.service.recon.api.feign;

import org.springframework.cloud.openfeign.FeignClient;

 /**
  * @Description  mall api
  *   @Author lvzhen
  *   @Date 2022/11/14 09:38:11
  *  @version 1.0
  */

@FeignClient(value = "chydan-mall-biz", contextId = "chydan-mall")
public interface ChydanMallFeign {
	 /**
	  * 接口的定义
	  */

 }
