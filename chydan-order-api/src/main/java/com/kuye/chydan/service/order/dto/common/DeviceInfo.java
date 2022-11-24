package com.kuye.chydan.service.order.dto.common;

import lombok.Data;

/**
 * 设备信息
 * @author hanlu.che
 * @date 2022/8/17 10:29
 */

@Data
public class DeviceInfo {
	/**
	 * IMEI设备识别码
	 */
	private String imei;

	/**
	 * 用户IP地址
	 */
	private String ip;

	/**
	 * GPS经度
	 */
	private String gpsLongitude;

	/**
	 * GPS纬度
	 */
	private String gpsLatitude;

	/**
	 * 设备操作系统
	 */
	private String system;

	/**
	 * 设备品牌
	 */
	private String brand;

	/**
	 * 设备型号
	 */
	private String model;

	/**
	 * 网络类型
	 */
	private String networkType;

	/**
	 * 登录时间 格式: YYYY-MM-DD hh24:mm:ss
	 */
	private String loginTime;

}
