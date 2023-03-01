package com.kuye.chydan.service.market.dto.req.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @author taoye
 * @description 发送验证码
 * @date 2023-02-21 13:35
 */
@Data
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class UserPhoneReq  {

	/**
	 * 手机号
	 */
	private String userPhone;


}
