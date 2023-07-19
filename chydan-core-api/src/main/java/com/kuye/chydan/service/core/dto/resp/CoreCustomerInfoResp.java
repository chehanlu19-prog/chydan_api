package com.kuye.chydan.service.core.dto.resp;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author ：ali.lv
 * @date ：Created in 2023/05/05 10:17
 * @modified By：
 * @version:
 */
@Slf4j
@Data
public class CoreCustomerInfoResp implements Serializable{
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty(value="主键")
    private String customerId;

    /**
     * 手机号
     */
    @ApiModelProperty(value="手机号")
    private String mobile;

    /**
     * 用户名
     */
    @ApiModelProperty(value="用户名")
    private String customerName;

    /**
     * 头像
     */
    @ApiModelProperty(value="头像")
    private String avatar;

    @ApiModelProperty(value="昵称")
    private String nickname;

    /**
     * 登录密码
     */
    @ApiModelProperty(value="登录密码")
    private String password;



    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="状态;0黑名单 1名单 ｜默认为1")
    private String status;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="第三方账号唯一id")
    private String socialAppId;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="第三方openId")
    private String socialOpenId;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="第三方来源")
    private String socialType;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="第三账号绑定状态")
    private String bindFlag;

    /**
     * 身份证号
     */
    @ApiModelProperty(value="身份证号")
    private String idNo;

    /**
     * 姓名
     */
    @ApiModelProperty(value="姓名")
    private String idName;

    /**
     * 身份证类型
     */
    @ApiModelProperty(value="身份证类型")
    private String idType;

    /**
     * 生日
     */
    @ApiModelProperty(value="生日")
    private String birthday;

    /**
     * 身份归属地
     */
    @ApiModelProperty(value="身份归属地")
    private String idProvince;

	@ApiModelProperty(value="性别")
	private String gender;

    /**
     * 身份归属市
     */
    @ApiModelProperty(value="身份归属市")
    private String idCity;

    /**
     * 手机归属省
     */
    @ApiModelProperty(value="手机归属省")
    private String mobileProvince;

    /**
     * 手机归属市
     */
    @ApiModelProperty(value="手机归属市")
    private String mobileCity;

    /**
     * 认证授信状态:NO_REAL_NAME 未实名REAL_NAME_FAIL 实名失败NO_FACE 未人脸FACE_FAIL 人脸未通过NO_CREDIT 未授信 CREDIT_FAIL 授信失败CREDIT_SUCC 授信成功
     */
    @ApiModelProperty(value="认证授信状态:NO_REAL_NAME 未实名REAL_NAME_FAIL 实名失败NO_FACE 未人脸FACE_FAIL 人脸未通过NO_CREDIT 未授信 CREDIT_FAIL 授信失败CREDIT_SUCC 授信成功")
    private String authStatus;

    /**
     * 身份归属地
     */
    @ApiModelProperty(value="身份归属地")
    private String faceImg;

    /**
     * 新客标识
     */
    @ApiModelProperty(value="新客标识")
    private String newFlag;

    @ApiModelProperty("曾用手机号")
    private String usedMobile;

    @ApiModelProperty("最近登录时间")
    private LocalDateTime lastLoginTime;
}
