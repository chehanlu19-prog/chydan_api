package com.kuye.chydan.common.core.constant;

import java.io.Serializable;
import java.util.List;

/**
 * @version 1.0
 * @Description
 * @Author: lvzhen
 * @Date: 2022/8/22 15:16
 */
public class Page<T> implements Serializable {
	protected List<T> records;
	protected long total;
	protected long size;
	protected long current;
}
