package com.kuye.chydan.service.recon.api.feign;

import com.kuye.chydan.common.core.constant.R;
import com.kuye.chydan.common.core.dto.v2.SingleResponse;
import com.kuye.chydan.service.recon.dto.DownloadBillReqDto;
import com.kuye.chydan.service.recon.dto.DownloadBillRespDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author wd
 * @program: woopay
 * @description: 对账feign服务
 * @date 2021-06-01 10:31:32
 * @Version 1.0
 */

@FeignClient(value = "chydan-recon-biz", contextId = "chydan-recon-1")
public interface ChydanReconFeign {

	//TODO 原来的
	@PostMapping("/reconciliation/billFile/getDownloadUrl")
	R<DownloadBillRespDto> getReOrganBillFileLog(@RequestBody DownloadBillReqDto downloadBillReqDto);

	//TODO 重构后的
	@PostMapping("/api/recon/billFile/getDownloadUrl")
	SingleResponse<DownloadBillRespDto> getReconBillFileLog(@RequestBody DownloadBillReqDto downloadBillReqDto);
}
