package com.kuye.chydan.service.order.dto.req.account;

import com.kuye.chydan.common.core.dto.v2.Validate;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author ：hwx
 * @date ：Created in 2022/9/8 13:39
 * @description：账户/账簿划转记账
 * @modified By：
 * @version:
 */
@Data
public class TransAcctReqDto implements Serializable, Validate {

    @ApiModelProperty(value="付款电子账户号")
    private String payAcctkNo;

    @ApiModelProperty(value="付款电子账簿号")
    private String payBookNo;

    @ApiModelProperty(value="收款电子账簿号")
    private String recvBookNo;

    @ApiModelProperty(value="收款电子账户号")
    private String recvAcctNo;

    @ApiModelProperty(value="金额")
    private String amount;

    @ApiModelProperty(value="流水号")
    private String tradeNo;

    @Override
    public void validateParam() {
        ParamValidateUtils.validate(this);
    }
}
