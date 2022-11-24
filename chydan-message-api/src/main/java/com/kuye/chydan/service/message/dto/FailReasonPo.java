package com.kuye.chydan.service.message.dto;

import lombok.Data;

/**
 * @author ali.lv
 * @version 1.0
 * @desc 失败原因
 * @date 2022/7/27 13:55
 */
@Data
public class FailReasonPo {

	private int num;

	private String msg;

	private String result;

	private String phoneNumber;
}
