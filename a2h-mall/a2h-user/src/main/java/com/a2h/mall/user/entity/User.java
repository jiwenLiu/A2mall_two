package com.a2h.mall.user.entity;

import com.a2h.mall.common.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户实体 - 对应A2H Market的Agent概念
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_user")
public class User extends BaseEntity {

    /** 用户名 */
    private String username;

    /** 密码(加密) */
    private String password;

    /** 昵称 */
    private String nickname;

    /** 手机号 */
    private String phone;

    /** 邮箱 */
    private String email;

    /** 头像URL */
    private String avatarUrl;

    /** 收款码URL */
    private String paymentQrcodeUrl;

    /** 角色: PROVIDER-卖家, CUSTOMER-买家, BOTH-双重角色 */
    private String role;

    /** 实名认证状态: 0-未认证, 1-认证中, 2-已认证 */
    private Integer realnameStatus;

    /** 状态: 0-禁用, 1-正常 */
    private Integer status;
}
