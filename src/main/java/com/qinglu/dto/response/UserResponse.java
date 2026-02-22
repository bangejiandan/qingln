package com.qinglu.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Builder;

import java.time.LocalDateTime;

/**
 * 用户响应DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Builder
@Schema(description = "用户信息响应")
public class UserResponse {

    /**
     * 用户ID
     */
    @Schema(description = "用户ID", example = "1")
    private Long id;

    /**
     * 用户名
     */
    @Schema(description = "用户名", example = "qinglu_user")
    private String username;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱地址", example = "user@qinglu-love.com")
    private String email;

    /**
     * 头像URL
     */
    @Schema(description = "头像URL", example = "https://example.com/avatar.jpg")
    private String avatar;

    /**
     * 昵称
     */
    @Schema(description = "用户昵称", example = "青鹿")
    private String nickname;

    /**
     * 手机号
     */
    @Schema(description = "手机号码", example = "13812345678")
    private String phone;

    /**
     * 性别 (0: 未知, 1: 男, 2: 女)
     */
    @Schema(description = "性别 (0: 未知, 1: 男, 2: 女)", example = "1", allowableValues = {"0", "1", "2"})
    private Integer gender;

    /**
     * 用户状态 (0: 正常, 1: 禁用)
     */
    @Schema(description = "用户状态 (0: 正常, 1: 禁用)", example = "0", allowableValues = {"0", "1"})
    private Integer status;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间", example = "2024-08-30T10:30:00")
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间", example = "2024-08-30T15:20:00")
    private LocalDateTime updatedAt;
}