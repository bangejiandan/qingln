package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import com.qinglu.dto.request.NotificationRequest;
import com.qinglu.dto.response.NotificationResponse;
import com.qinglu.entity.Notification;
import com.qinglu.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 通知控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
@Tag(name = "通知管理", description = "通知相关接口")
public class NotificationController {

    private final NotificationService notificationService;

    /**
     * 将Notification实体转换为NotificationResponse
     */
    private NotificationResponse convertToResponse(Notification notification) {
        if (notification == null) {
            return null;
        }
        NotificationResponse response = new NotificationResponse();
        response.setId(notification.getId());
        response.setUserId(notification.getUserId());
//        response.setTitle(notification.getTitle()); // 实体类中没有title字段
        response.setContent(notification.getContent());
        response.setType(notification.getType());
        response.setTypeName(getTypeName(notification.getType()));
        response.setPriority(notification.getPriority());
        response.setPriorityName(getPriorityName(notification.getPriority()));
        // 使用正确的字段名relatedUrl
        response.setLink(notification.getRelatedUrl());
        response.setIsRead(notification.getIsRead() != null && notification.getIsRead() == 1);
        response.setCreateTime(notification.getCreateTime());
        response.setUpdateTime(notification.getUpdateTime());
//        response.setReadTime(notification.getReadTime()); // 实体类中没有readTime字段
        // 使用正确的字段名extraData
        response.setExtraInfo(notification.getExtraData());
        return response;
    }

    /**
     * 获取通知类型名称
     */
    private String getTypeName(Integer type) {
        switch (type) {
            case 1: return "系统通知";
            case 2: return "消息提醒";
            case 3: return "活动通知";
            default: return "未知";
        }
    }

    /**
     * 获取优先级名称
     */
    private String getPriorityName(Integer priority) {
        switch (priority) {
            case 0: return "普通";
            case 1: return "重要";
            case 2: return "紧急";
            default: return "普通";
        }
    }

    @Operation(
        summary = "获取用户的通知列表", 
        description = "分页获取用户的所有通知"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}")
    public ApiResult<List<NotificationResponse>> getNotificationsByUserId(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "每页数量", required = true, example = "10") 
            @RequestParam Integer limit, 
            @Parameter(description = "页码", required = true, example = "1") 
            @RequestParam Integer page) {
        try {
            List<Notification> notifications = notificationService.getNotificationsByUserId(userId, limit, page);
            List<NotificationResponse> responses = notifications.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取通知列表成功", responses);
        } catch (Exception e) {
            log.error("获取通知列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取通知列表失败: " + e.getMessage());
        }
    }

    @Operation(
        summary = "根据已读状态获取通知", 
        description = "分页获取用户指定已读状态的通知"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/status")
    public ApiResult<List<NotificationResponse>> getNotificationsByUserIdAndIsRead(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "已读状态（0: 未读，1: 已读）", required = true, example = "0") 
            @RequestParam Integer isRead, 
            @Parameter(description = "每页数量", required = true, example = "10") 
            @RequestParam Integer limit, 
            @Parameter(description = "页码", required = true, example = "1") 
            @RequestParam Integer page) {
        try {
            List<Notification> notifications = notificationService.getNotificationsByUserIdAndIsRead(userId, isRead, limit, page);
            List<NotificationResponse> responses = notifications.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取通知列表成功", responses);
        } catch (Exception e) {
            log.error("获取通知列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取通知列表失败: " + e.getMessage());
        }
    }

    @Operation(
        summary = "根据类型获取通知", 
        description = "分页获取用户指定类型的通知"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/type")
    public ApiResult<List<NotificationResponse>> getNotificationsByUserIdAndType(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "通知类型", required = true, example = "1") 
            @RequestParam Integer type, 
            @Parameter(description = "每页数量", required = true, example = "10") 
            @RequestParam Integer limit, 
            @Parameter(description = "页码", required = true, example = "1") 
            @RequestParam Integer page) {
        try {
            List<Notification> notifications = notificationService.getNotificationsByUserIdAndType(userId, type, limit, page);
            List<NotificationResponse> responses = notifications.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取通知列表成功", responses);
        } catch (Exception e) {
            log.error("获取通知列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取通知列表失败: " + e.getMessage());
        }
    }

    @Operation(
        summary = "标记通知为已读", 
        description = "将指定通知标记为已读状态"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "标记成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "通知不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{notificationId}/read")
    public ApiResult<Boolean> markAsRead(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "通知ID", required = true, example = "1") 
            @PathVariable Long notificationId) {
        try {
            boolean success = notificationService.markAsRead(userId, notificationId);
            return ApiResult.success("标记为已读成功", success);
        } catch (RuntimeException e) {
            log.error("标记通知为已读失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("标记通知为已读失败: {}", e.getMessage(), e);
            return ApiResult.error("标记为已读失败");
        }
    }

    @Operation(
        summary = "标记所有通知为已读", 
        description = "将用户的所有通知标记为已读状态"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "标记成功", 
            content = @Content(schema = @Schema(implementation = Integer.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/read-all")
    public ApiResult<Integer> markAllAsRead(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId) {
        try {
            int count = notificationService.markAllAsRead(userId);
            return ApiResult.success("标记所有通知为已读成功", count);
        } catch (Exception e) {
            log.error("标记所有通知为已读失败: {}", e.getMessage(), e);
            return ApiResult.error("标记所有通知为已读失败");
        }
    }

    @Operation(
        summary = "获取未读通知数量", 
        description = "获取用户的未读通知数量"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Integer.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/unread-count")
    public ApiResult<Integer> getUnreadCount(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId) {
        try {
            int count = notificationService.getUnreadCount(userId);
            return ApiResult.success(count);
        } catch (Exception e) {
            log.error("获取未读通知数量失败: {}", e.getMessage(), e);
            return ApiResult.error("获取未读通知数量失败");
        }
    }

    @Operation(
        summary = "删除通知", 
        description = "删除用户的指定通知（逻辑删除）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "通知不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/user/{userId}/{notificationId}")
    public ApiResult<Boolean> deleteNotification(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "通知ID", required = true, example = "1") 
            @PathVariable Long notificationId) {
        try {
            boolean success = notificationService.deleteNotification(userId, notificationId);
            return ApiResult.success("删除通知成功", success);
        } catch (RuntimeException e) {
            log.error("删除通知失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除通知失败: {}", e.getMessage(), e);
            return ApiResult.error("删除通知失败");
        }
    }

    @Operation(
        summary = "批量删除通知", 
        description = "批量删除用户的通知（逻辑删除）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Integer.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/user/{userId}/batch")
    public ApiResult<Integer> batchDeleteNotifications(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "通知ID列表", required = true) 
            @RequestBody List<Long> notificationIds) {
        try {
            int count = notificationService.batchDeleteNotifications(userId, notificationIds);
            return ApiResult.success("批量删除通知成功", count);
        } catch (RuntimeException e) {
            log.error("批量删除通知失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("批量删除通知失败: {}", e.getMessage(), e);
            return ApiResult.error("批量删除通知失败");
        }
    }

    @Operation(
        summary = "创建通知", 
        description = "创建新的通知（通常由系统调用）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "创建成功", 
            content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping
    public ApiResult<NotificationResponse> createNotification(
            @Valid @RequestBody NotificationRequest notificationRequest) {
        try {
            // 转换请求DTO为实体
            Notification notification = new Notification();
            notification.setUserId(notificationRequest.getUserId());
// 由于 Notification 类没有 setTitle 方法，此代码行暂时注释掉
// notification.setTitle(notificationRequest.getTitle());
            notification.setContent(notificationRequest.getContent());
            notification.setType(notificationRequest.getType());
            notification.setPriority(notificationRequest.getPriority());
            // 使用正确的字段名relatedUrl替代link
            notification.setRelatedUrl(notificationRequest.getLink());
            // 类型转换：Boolean转Integer (false -> 0, true -> 1)            
            notification.setIsRead(notificationRequest.getIsRead() ? 1 : 0);
            // 使用正确的字段名extraData替代extraInfo
            notification.setExtraData(notificationRequest.getExtraInfo());
            
            // 创建通知
            Notification createdNotification = notificationService.createNotification(notification);
            
            // 转换为响应DTO
            NotificationResponse response = convertToResponse(createdNotification);
            return ApiResult.success("创建通知成功", response);
        } catch (Exception e) {
            log.error("创建通知失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "根据日期范围获取通知", 
        description = "分页获取用户在指定日期范围内的通知"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/date-range")
    public ApiResult<List<NotificationResponse>> getNotificationsByDateRange(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "开始日期时间", required = true, example = "2024-01-01T00:00:00") 
            @RequestParam LocalDateTime startDate, 
            @Parameter(description = "结束日期时间", required = true, example = "2024-12-31T23:59:59") 
            @RequestParam LocalDateTime endDate, 
            @Parameter(description = "每页数量", required = true, example = "10") 
            @RequestParam Integer limit, 
            @Parameter(description = "页码", required = true, example = "1") 
            @RequestParam Integer page) {
        try {
            List<Notification> notifications = notificationService.getNotificationsByDateRange(userId, startDate, endDate, limit, page);
            List<NotificationResponse> responses = notifications.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取通知列表成功", responses);
        } catch (Exception e) {
            log.error("获取通知列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取通知列表失败: " + e.getMessage());
        }
    }

    @Operation(
        summary = "根据优先级获取通知", 
        description = "分页获取用户指定优先级的通知"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/priority")
    public ApiResult<List<NotificationResponse>> getNotificationsByPriority(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "优先级", required = true, example = "1") 
            @RequestParam Integer priority, 
            @Parameter(description = "每页数量", required = true, example = "10") 
            @RequestParam Integer limit, 
            @Parameter(description = "页码", required = true, example = "1") 
            @RequestParam Integer page) {
        try {
            List<Notification> notifications = notificationService.getNotificationsByPriority(userId, priority, limit, page);
            List<NotificationResponse> responses = notifications.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取通知列表成功", responses);
        } catch (Exception e) {
            log.error("获取通知列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取通知列表失败: " + e.getMessage());
        }
    }

    @Operation(
        summary = "获取最近的通知", 
        description = "获取用户最近的N条通知"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/recent")
    public ApiResult<List<NotificationResponse>> getRecentNotifications(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "获取数量", required = true, example = "5") 
            @RequestParam Integer count) {
        try {
            List<Notification> notifications = notificationService.getRecentNotifications(userId, count);
            List<NotificationResponse> responses = notifications.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取最近通知成功", responses);
        } catch (Exception e) {
            log.error("获取最近通知失败: {}", e.getMessage(), e);
            return ApiResult.error("获取最近通知失败: " + e.getMessage());
        }
    }
}