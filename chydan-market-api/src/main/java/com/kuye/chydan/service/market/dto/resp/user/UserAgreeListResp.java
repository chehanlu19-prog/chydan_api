package com.kuye.chydan.service.market.dto.resp.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author taoye
 * @description 推广员协议
 * @date 2023-02-21 15:22
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAgreeListResp {

	/**
	 * 签署的标致 true:需要签署 false:不需要签署
	 */
	private Boolean signStatus;

	private List<UserAgreementDto> agreeData;
}
