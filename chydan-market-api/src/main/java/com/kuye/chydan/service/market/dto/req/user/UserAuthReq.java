package com.kuye.chydan.service.market.dto.req.user;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.annotation.Pattern;
import com.kuye.chydan.common.core.annotation.RangeLength;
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

	@NotNull
	private String phoneNumber;

	@NotNull
	@Pattern(regexp = "")
	private String userName;

	@NotNull
	@RangeLength(min = 18, max = 18)
	private String idCard;

	@NotNull
	@RangeLength(max = 6, min = 6)
	private String verifyCode;

	private List<String> id;


}
