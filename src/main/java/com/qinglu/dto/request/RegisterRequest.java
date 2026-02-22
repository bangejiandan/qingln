package com.qinglu.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 用户注册请求DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Schema(description = "用户注册请求")
public class RegisterRequest {

    /**
     * 用户名
     */
    @Schema(description = "用户名", example = "qinglu_user", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 20, message = "用户名长度必须在3-20之间")
    private String username;

    /**
     * 密码
     */
    @Schema(description = "密码", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度必须在6-20之间")
    private String password;

    /**
     * 确认密码
     */
    @Schema(description = "确认密码", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱地址", example = "user@qinglu-love.com", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 昵称
     */
    @Schema(description = "用户昵称", example = "青鹿")
    @Size(max = 30, message = "昵称长度不能超过30")
    private String nickname;

    /**
     * 手机号
     */
    @Schema(description = "手机号码", example = "13812345678")
    @Size(max = 15, message = "手机号长度不能超过15")
    private String phone;

    /**
     * 性别 (0: 未知, 1: 男, 2: 女)
     */
    @Schema(description = "性别 (0: 未知, 1: 男, 2: 女)", example = "1", allowableValues = {"0", "1", "2"})
    private Integer gender;
}