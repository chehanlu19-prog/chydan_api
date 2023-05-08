package com.kuye.chydan.service.core.dto.card;

import lombok.Data;

import java.util.List;

/**
 * Description:
 * User: li.xiang
 * Date:2023/5/8 10:10
 */
@Data
public class OrganCardQueryRespDto {

	private List<OrganCardDto> organCardList;

	private List<StoreCardDto> storeCardList;



}
