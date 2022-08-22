package com.kuye.chydan.service.order.dto.builder;

import com.kuye.chydan.common.core.util.BeanUtils;
import com.kuye.chydan.service.order.dto.OrderLogFundDto;
import com.kuye.chydan.service.order.dto.OrderLogGalleryDto;
import com.kuye.chydan.service.order.dto.req.account.ElecBookPo;

import java.time.LocalDateTime;

/**
 * @author Nemo
 * @description TODO
 * @createTime 2021/12/18 10:21
 */
public class OrderLogGalleryBuilder extends OrderLogGalleryDto {

    private OrderLogGalleryBuilder() {
        super();
    }

    private static com.kuye.chydan.service.order.dto.builder.OrderLogGalleryBuilder instance() {
        return new com.kuye.chydan.service.order.dto.builder.OrderLogGalleryBuilder();
    }

    public static OrderLogGalleryBuilder init(OrderLogFundDto orderLogFund, ElecBookPo elecBookPo) {
        OrderLogGalleryBuilder builder = instance();
        builder.setOrderId(orderLogFund.getOrderId());
        builder.setOrderType("02");
        builder.setPyerId(elecBookPo.getOutUserId());
        builder.setPyerName(elecBookPo.getAcctName());
        builder.setPyeeNo(orderLogFund.getBlngSrcId());
        builder.setPyeeId(elecBookPo.getOutUserId());
        builder.setPyeeName(elecBookPo.getAcctName());
        builder.setAmt(orderLogFund.getActionAmt());
        // 1 待支付、2 支付中、3 已支付、4支付失败 5 已记账
        builder.setTrxStatus("1");
        LocalDateTime now = LocalDateTime.now();
        builder.setCreatedTime(now);
        builder.setUpdatedTime(now);
        builder.setDeletedFlag("0");
        return builder;
    }

    public OrderLogGalleryDto build() {
        return BeanUtils.copyProperties(this, OrderLogGalleryDto.class);
    }
}
