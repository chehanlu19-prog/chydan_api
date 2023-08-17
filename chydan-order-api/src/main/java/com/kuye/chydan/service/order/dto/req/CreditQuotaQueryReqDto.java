package com.kuye.chydan.service.order.dto.req;

import com.kuye.chydan.common.core.annotation.NotNull;
import com.kuye.chydan.common.core.dto.v2.Validate;
import com.kuye.chydan.common.core.util.ParamValidateUtils;
import com.kuye.chydan.service.order.dto.req.orderbizinfo.DevcInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description:用户授信信息查询
 * @Auther: li.xiang
 * @create: 2021/11/22
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "用户授信信息查询")
public class CreditQuotaQueryReqDto implements Validate {

    @NotNull
    @ApiModelProperty(value = "查询类型")
    private String queryType;

    @NotNull
    @ApiModelProperty(value = "用户号")
    private String userId;

	@ApiModelProperty(value = "订单号")
	private String orderId;

    @NotNull
	@ApiModelProperty(value = "ip及其他设备信息")
	private DevcInfo devcInfo;

    @Override
    public void validateParam() {
		ParamValidateUtils.validate(this);
    }

    public static CreditQuotaQueryReqDto build(String queryType, String userId,String orderId,DevcInfo devcInfo) {
        return new CreditQuotaQueryReqDto(queryType, userId,orderId,devcInfo);
    }
}
