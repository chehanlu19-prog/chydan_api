package com.kuye.chydan.service.core.dto.card;

import lombok.Data;

import java.util.List;

/**
 * Description:
 * User: li.xiang
 * Date:2023/5/12 13:46
 */
@Data
public class CardLibraryBatchRespDto {

	private List<CardQueryRespDto> cardList;

	private List<ContentLibraryDto> libraryList;
}
