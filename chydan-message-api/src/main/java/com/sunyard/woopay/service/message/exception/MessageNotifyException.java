package com.sunyard.woopay.service.message.exception;


import com.kuye.chydan.common.core.constant.enums.EnumAware;
import com.kuye.chydan.common.core.exception.BaseException;

/**
 * @author Thud
 * @date 2019/12/19 11:00
 */
public class MessageNotifyException extends BaseException {
    public MessageNotifyException(EnumAware enumAware, Throwable e) {
        super(enumAware, e);
    }

    public MessageNotifyException(EnumAware enumAware) {
        super(enumAware);
    }

    public MessageNotifyException(String errorCode, String errorMsg) {
        super(errorCode, errorMsg);
    }

    public MessageNotifyException(String errorCode, String errorMsg, Throwable e) {
        super(errorCode, errorMsg, e);
    }
}
