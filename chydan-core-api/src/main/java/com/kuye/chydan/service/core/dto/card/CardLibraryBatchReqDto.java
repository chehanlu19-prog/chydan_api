package com.kuye.chydan.service.core.dto.card;

import lombok.Data;

import java.util.List;

/**
 * Description:
 * User: li.xiang
 * Date:2023/5/12 13:43
 */
@Data
public class CardLibraryBatchReqDto {

	private List<String> cardIds;

	private List<String> libraryIds;

}
