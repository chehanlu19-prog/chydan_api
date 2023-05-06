package com.kuye.chydan.common.core.dto.v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.SpringSecurityCoreVersion;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class ChydanPayUser extends User {
    private static final long serialVersionUID = SpringSecurityCoreVersion.SERIAL_VERSION_UID;

    /**
     * 用户ID
     */
    @Getter
    private String customerId;

    /**
     * 部门ID
     */
    @Getter
    private String customerName;

    /**
     * 手机号
     */
    @Getter
    private String mobile;

    /**
     * 租户ID
     */
    @Getter
    private String nickname;

    @ApiModelProperty(value="第三方账号唯一id")
    private String socialAppId;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    @ApiModelProperty(value="第三方openId")
    private String socialOpenId;

    /**
     * 机构类型
     */
    @Getter
    private String status;


    /**
     * 机构类型
     */
    @Getter
    private String password;

    @JsonCreator
    public ChydanPayUser(@JsonProperty("customerId") String customerId, @JsonProperty("customerName") String customerName,
                      @JsonProperty("mobile") String mobile,
                      @JsonProperty("socialOpenId") String socialOpenId, @JsonProperty("socialAppId") String socialAppId,
                      @JsonProperty("status") String status, @JsonProperty("enabled") boolean enabled,
                      @JsonProperty("accountNonExpired") boolean accountNonExpired,
                      @JsonProperty("credentialsNonExpired") boolean credentialsNonExpired,
                      @JsonProperty("accountNonLocked") boolean accountNonLocked,
                      @JsonProperty("authorities") Collection<? extends GrantedAuthority> authorities,
                      @JsonProperty("password") String password, @JsonProperty("nickname") String nickname) {
        super(customerId, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobile = mobile;
        this.socialOpenId = socialOpenId;
        this.socialAppId = socialAppId;
        this.status = status;
        this.password = password;
        this.nickname=nickname;
    }
}
