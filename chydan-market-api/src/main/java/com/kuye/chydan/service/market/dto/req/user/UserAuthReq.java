package com.kuye.chydan.service.market.dto.req.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author taoye
 * @description
 * @date 2023-02-21 15:53
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAuthReq  {


	private String userPhone;


	private String userName;


	private String idCard;


	private String verifyCode;

	private List<String> ids;

	/**
	 * 员工号
	 */
	private String employeeId;


}
