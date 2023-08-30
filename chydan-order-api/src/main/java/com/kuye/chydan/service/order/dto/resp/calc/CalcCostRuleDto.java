package com.kuye.chydan.service.order.dto.resp.calc;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @author taoye
 * @description
 * @date 2023-08-30 10:12
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CalcCostRuleDto {

    @ApiModelProperty(value="规则编号")
    private String ruleId;

    /**
     * 规则名称
     */
    @ApiModelProperty(value="规则名称")
    private String ruleName;

    /**
     * 所属源类型
     */
    @ApiModelProperty(value="机构类型")
    private String organType;

    /**
     * 所属源编号
     */
    @ApiModelProperty(value="机构编号")
    private String organId;

    /**
     * 所属通道编号
     */
    @ApiModelProperty(value="所属通道编号")
    private String galleryNo;

    /**
     * 计费类型
     */
    @ApiModelProperty(value="计费类型")
    private String type;

    /**
     * 产品码
     * {@link  com.kuye.chydan.common.core.constant.enums.ProductCodeEnum}
     * 原字段category 计费类目
     */
    @ApiModelProperty(value="产品码")
    private String productCode;

    /**
     * 计费公式
     */
    @ApiModelProperty(value="计费公式")
    private String formula;

    /**
     * 状态
     */
    @ApiModelProperty(value="状态")
    private String status;

    /**
     * 删除标记
     */
    @ApiModelProperty(value="删除标记")
    private String deletedFlag;

    /**
     * 支付方式编号
     * {@link com.kuye.chydan.common.core.constant.enums.PayType}
     * 原字段payMethId
     */

    @ApiModelProperty(value = "支付方式")
    private String payType;

    /**
     * 创建人
     */
    @ApiModelProperty(value="创建人")
    private String createdUserId;

    /**
     * 变更人
     */
    @ApiModelProperty(value="变更人")
    private String updatedUserId;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value="创建时间")
    private String createdTime;

    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value="更新时间")
    private String updatedTime;


    /**
     * 有效开始时间
     * 新增时，
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value="有效开始时间")
    private String effectStartTime;

    /**
     * 有效结束时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value="有效结束时间 默认2099-23:59:59")
    private String effectEndTime;
}
