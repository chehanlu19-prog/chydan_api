package com.kuye.chydan.service.order.dto.builder;

import com.kuye.chydan.common.core.util.BeanUtils;
import com.kuye.chydan.service.order.dto.OrderLogFundDto;
import com.kuye.chydan.service.order.dto.req.GalleryCreateReqDto;
import com.kuye.chydan.service.order.dto.req.account.ElecBookPo;

/**
 * @author Nemo
 * @description TODO
 * @createTime 2021/12/18 11:19
 */
public class GalleryCreateReqDtoBuilder extends GalleryCreateReqDto {
    private GalleryCreateReqDtoBuilder() {
        super();
    }

    public static com.kuye.chydan.service.order.dto.builder.GalleryCreateReqDtoBuilder instance() {
        return new com.kuye.chydan.service.order.dto.builder.GalleryCreateReqDtoBuilder();
    }

    public static com.kuye.chydan.service.order.dto.builder.GalleryCreateReqDtoBuilder initRecharge(OrderLogFundDto orderLogFund, ElecBookPo elecBookPo) {
        com.kuye.chydan.service.order.dto.builder.GalleryCreateReqDtoBuilder builder = instance();
        builder.setOrderId(orderLogFund.getOrderId());
        builder.setOrderType("02");
        builder.setPyerNo(orderLogFund.getBlngSrcId());
        builder.setPyerId(elecBookPo.getOutUserId());
        builder.setPyerName(elecBookPo.getAcctName());
        builder.setPyeeNo(orderLogFund.getBlngSrcId());
        builder.setPyeeId(elecBookPo.getOutUserId());
        builder.setPyeeName(elecBookPo.getAcctName());
        builder.setAmt(orderLogFund.getActionAmt());
        return builder;
    }

    public GalleryCreateReqDto build() {
        return BeanUtils.copyProperties(this, GalleryCreateReqDto.class);
    }

    public static com.kuye.chydan.service.order.dto.builder.GalleryCreateReqDtoBuilder initWithdraw(OrderLogFundDto orderLogFund) {
        com.kuye.chydan.service.order.dto.builder.GalleryCreateReqDtoBuilder builder = instance();
        builder.setOrderId(orderLogFund.getOrderId());
        builder.setOrderType("02");
        builder.setPyerNo(orderLogFund.getBlngSrcId());
        builder.setPyeeNo(orderLogFund.getBlngSrcId());
        builder.setAmt(orderLogFund.getActionAmt());
        return builder;    }
}
