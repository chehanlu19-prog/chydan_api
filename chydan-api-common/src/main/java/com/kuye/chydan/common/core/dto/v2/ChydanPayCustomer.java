package com.kuye.chydan.common.core.dto.v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.SpringSecurityCoreVersion;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class ChydanPayCustomer extends User {
    private static final long serialVersionUID = SpringSecurityCoreVersion.SERIAL_VERSION_UID;

    /**
     * 用户ID
     */
    @Getter
    @Setter
    private String customerId;

    /**
     * 部门ID
     */
    @Getter
    @Setter
    private String customerName;

    /**
     * 手机号
     */
    @Getter
    @Setter
    private String mobile;

    /**
     * 昵称
     */
    @Getter
    @Setter
    private String nickname;

    /**
     * 头像
     */
    @Getter
    @Setter
    private String avatar;

    @Getter
    @Setter
    private String socialAppId;

    @Getter
    @Setter
    private String socialOpenId;

    /**
     * 状态;0黑名单 1名单 ｜默认为1
     */
    //第三
    @Getter
    @Setter
    private String status;

    @Getter
    @Setter
    private String socialType;



    @JsonCreator
    public ChydanPayCustomer(@JsonProperty("customerId") String customerId, @JsonProperty("customerName") String customerName,
                             @JsonProperty("mobile") String mobile,
                             @JsonProperty("socialOpenId") String socialOpenId, @JsonProperty("socialAppId") String socialAppId,
                             @JsonProperty("status") String status, @JsonProperty("enabled") boolean enabled,
                             @JsonProperty("accountNonExpired") boolean accountNonExpired,
                             @JsonProperty("credentialsNonExpired") boolean credentialsNonExpired,
                             @JsonProperty("accountNonLocked") boolean accountNonLocked,
                             @JsonProperty("authorities") Collection<? extends GrantedAuthority> authorities,
                             @JsonProperty("password") String password, @JsonProperty("nickname") String nickname,
                             @JsonProperty("avatar") String avatar, @JsonProperty("socialType") String socialType) {
        super(customerId, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobile = mobile;
        this.socialOpenId = socialOpenId;
        this.socialAppId = socialAppId;
        this.status = status;
        this.avatar = avatar;
        this.nickname=nickname;
        this.socialType=socialType;
    }
}
