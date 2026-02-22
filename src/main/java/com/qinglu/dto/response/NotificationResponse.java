package com.qinglu.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 通知响应DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Schema(description = "通知响应数据")
public class NotificationResponse {

    @Schema(description = "通知ID", example = "1")
    private Long id;

    @Schema(description = "接收用户ID", example = "1")
    private Long userId;

    @Schema(description = "通知标题", example = "新消息提醒")
    private String title;

    @Schema(description = "通知内容", example = "您收到了一条新消息，请及时查看")
    private String content;

    @Schema(description = "通知类型 (1:系统通知, 2:消息提醒, 3:活动通知)", example = "1")
    private Integer type;

    @Schema(description = "通知类型名称", example = "系统通知")
    private String typeName;

    @Schema(description = "优先级 (0:普通, 1:重要, 2:紧急)", example = "0")
    private Integer priority;

    @Schema(description = "优先级名称", example = "普通")
    private String priorityName;

    @Schema(description = "相关链接", example = "https://example.com/message/123")
    private String link;

    @Schema(description = "是否已读", example = "false")
    private Boolean isRead;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间", example = "2024-08-30 12:30:45")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新时间", example = "2024-08-30 12:30:45")
    private LocalDateTime updateTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "读取时间", example = "2024-08-30 13:00:00")
    private LocalDateTime readTime;

    @Schema(description = "额外信息（JSON格式）", example = "{\"source\":\"system\",\"module\":\"message\"}")
    private String extraInfo;
}