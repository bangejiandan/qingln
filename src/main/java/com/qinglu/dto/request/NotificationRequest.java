package com.qinglu.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 通知请求DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Schema(description = "通知请求数据")
public class NotificationRequest {

    @Schema(description = "接收用户ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "接收用户ID不能为空")
    private Long userId;

    @Schema(description = "通知标题", example = "新消息提醒", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通知标题不能为空")
    private String title;

    @Schema(description = "通知内容", example = "您收到了一条新消息，请及时查看", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通知内容不能为空")
    private String content;

    @Schema(description = "通知类型 (1:系统通知, 2:消息提醒, 3:活动通知)", example = "1")
    private Integer type = 1;

    @Schema(description = "优先级 (0:普通, 1:重要, 2:紧急)", example = "0")
    private Integer priority = 0;

    @Schema(description = "相关链接", example = "https://example.com/message/123")
    private String link;

    @Schema(description = "是否已读", example = "false")
    private Boolean isRead = false;

    @Schema(description = "额外信息（JSON格式）", example = "{\"source\":\"system\",\"module\":\"message\"}")
    private String extraInfo;
}