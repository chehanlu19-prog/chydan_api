package com.kuye.chydan.service.market.dto.resp.wechat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author taoye
 * @description 获取公众号的access_token
 * @date 2023-03-03 13:46
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccessTokenResp {

	private String token;
}
