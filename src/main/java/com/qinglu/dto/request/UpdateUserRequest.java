package com.qinglu.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 更新用户信息请求DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
public class UpdateUserRequest {

    /**
     * 昵称
     */
    @Size(max = 30, message = "昵称长度不能超过30")
    private String nickname;

    /**
     * 邮箱
     */
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 手机号
     */
    @Size(max = 15, message = "手机号长度不能超过15")
    private String phone;

    /**
     * 性别 (0: 未知, 1: 男, 2: 女)
     */
    private Integer gender;

    /**
     * 头像URL
     */
    @Size(max = 500, message = "头像URL长度不能超过500")
    private String avatar;
}