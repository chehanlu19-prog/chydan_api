package com.kuye.chydan.api.common.exception;


import com.kuye.chydan.api.common.constant.EnumAware;
import com.kuye.chydan.common.core.exception.BaseException;

/**
 * @author wd
 * @program: woopay
 * @description: 参数校验非法异常
 * @date 2021-04-15 15:34:45
 * @Version 1.0
 */
public class ParamValidateIllegalException extends BaseException {

    public ParamValidateIllegalException(EnumAware enumAware, Throwable e) {
        super(enumAware, e);
    }

    public ParamValidateIllegalException(EnumAware enumAware) {
        super(enumAware);
    }

    public ParamValidateIllegalException(String errorCode, String errorMsg) {
        super(errorCode, errorMsg);
    }

    public ParamValidateIllegalException(String errorCode, String errorMsg, Throwable e) {
        super(errorCode, errorMsg, e);
    }

    public ParamValidateIllegalException(EnumAware enumAware, String... value) {
        super(enumAware, value);
    }
}
