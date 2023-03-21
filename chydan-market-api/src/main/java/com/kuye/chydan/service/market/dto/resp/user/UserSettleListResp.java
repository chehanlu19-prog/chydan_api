package com.kuye.chydan.service.market.dto.resp.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author taoye
 * @description
 * @date 2023-02-22 17:46
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSettleListResp {

	List<UserSettleResp> UserSettleResp;
}
