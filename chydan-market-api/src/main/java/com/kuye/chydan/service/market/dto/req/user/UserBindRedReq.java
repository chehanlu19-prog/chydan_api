package com.kuye.chydan.service.market.dto.req.user;

import com.kuye.chydan.common.core.annotation.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description 推广员绑定生成码
 * @date 2023-02-22 09:39
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserBindRedReq  {



	@NotNull
	private String redPacketCode;


}
