package com.kuye.chydan.service.order.dto.builder;

import com.kuye.chydan.common.core.util.BeanUtils;
import com.kuye.chydan.service.order.dto.req.account.AmtTradeAcctReqDto;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

/**
 * @author Nemo
 * @description TODO
 * @createTime 2021/12/19 12:55
 */
public class AmtTradeAcctReqDtoBuilder extends AmtTradeAcctReqDto {

    private AmtTradeAcctReqDtoBuilder() {
        super();
    }

    public static com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder instance() {
        return new com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder();
    }

    /*@ApiModelProperty(value = "账务类型：01-支付 02-退款 03-分账 04-提现 05-充值")
    public AmtTradeAcctReqDtoBuilder acctType(String acctType) {
        this.setAcctType(acctType);
        return this;
    }*/

    @ApiModelProperty(value = "所属源类型")
    public com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder blngSrcTp(String blngSrcTp) {
        this.setBlngSrcTp(blngSrcTp);
        return this;
    }

    @ApiModelProperty(value = "所属源编号")
    public com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder blngSrcId(String blngSrcId) {
        this.setBlngSrcId(blngSrcId);
        return this;
    }

    @ApiModelProperty(value = "通道编号")
    public com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder galleryId(String galleryId) {
        this.setGalleryId(galleryId);
        return this;
    }

    @ApiModelProperty(value = "电子账簿类型")
    public com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder bookType(String bookType) {
        this.setBookType(bookType);
        return this;
    }

    @ApiModelProperty(value = "交易场景")
    public com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder trxScenes(String trxScenes) {
        this.setTrxScenes(trxScenes);
        return this;
    }

    @ApiModelProperty(value = "订单编号")
    public com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder orderId(String orderId) {
        this.setOrderId(orderId);
        return this;
    }

    @ApiModelProperty(value = "记账金额")
    public com.kuye.chydan.service.order.dto.builder.AmtTradeAcctReqDtoBuilder acctAmt(BigDecimal acctAmt) {
        this.setAcctAmt(acctAmt);
        return this;
    }

    public AmtTradeAcctReqDto build() {
        return BeanUtils.copyProperties(this, AmtTradeAcctReqDto.class);
    }
}
