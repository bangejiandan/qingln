package com.qinglu.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 用户登录请求DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Schema(description = "用户登录请求")
public class LoginRequest {

    /**
     * 用户名或邮箱
     */
    @Schema(description = "用户名或邮箱", example = "qinglu_user", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户名或邮箱不能为空")
    private String username;

    /**
     * 密码
     */
    @Schema(description = "密码", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "密码不能为空")
    private String password;

    /**
     * 是否记住登录状态
     */
    @Schema(description = "是否记住登录状态", example = "false")
    private Boolean rememberMe = false;
}