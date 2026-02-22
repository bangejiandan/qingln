package com.qinglu.controller;

import com.qinglu.entity.Message;
import com.qinglu.service.MessageService;
import com.qinglu.common.ApiResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 留言控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
@Tag(name = "留言管理", description = "留言相关接口")
public class MessageController {

    private final MessageService messageService;

    @Operation(
        summary = "获取发送的留言", 
        description = "根据用户ID获取该用户发送的所有留言"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/sent")
    public ApiResult<List<Message>> getSentMessages(@RequestParam("userId") Long userId) {
        try {
            List<Message> messages = messageService.getMessagesBySenderId(userId);
            return ApiResult.success(messages);
        } catch (Exception e) {
            log.error("获取发送的留言失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }

    @Operation(
        summary = "获取收到的留言", 
        description = "根据用户ID获取该用户收到的所有留言"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/received")
    public ApiResult<List<Message>> getReceivedMessages(@RequestParam("userId") Long userId) {
        try {
            List<Message> messages = messageService.getMessagesByReceiverId(userId);
            return ApiResult.success(messages);
        } catch (Exception e) {
            log.error("获取收到的留言失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }

    @Operation(
        summary = "创建留言", 
        description = "创建新的留言"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "创建成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping
    public ApiResult<Message> createMessage(
            @Parameter(description = "发送者ID", required = true, example = "1") 
            @RequestParam Long senderId, 
            @Valid @RequestBody Message message) {
        try {
            Message createdMessage = messageService.createMessage(senderId, message);
            return ApiResult.success("创建成功", createdMessage);
        } catch (Exception e) {
            log.error("创建留言失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "更新留言", 
        description = "更新留言信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "更新成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "留言不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/{messageId}")
    public ApiResult<Message> updateMessage(
            @Parameter(description = "留言ID", required = true, example = "1") 
            @PathVariable Long messageId, 
            @Valid @RequestBody Message message) {
        try {
            Message updatedMessage = messageService.updateMessage(messageId, message);
            return ApiResult.success("更新成功", updatedMessage);
        } catch (RuntimeException e) {
            log.error("更新留言失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("更新留言失败: {}", e.getMessage(), e);
            return ApiResult.error("更新失败");
        }
    }

    @Operation(
        summary = "删除留言", 
        description = "删除指定的留言"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "留言不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/{messageId}")
    public ApiResult<Boolean> deleteMessage(
            @Parameter(description = "留言ID", required = true, example = "1") 
            @PathVariable Long messageId) {
        try {
            boolean success = messageService.deleteMessage(messageId);
            return ApiResult.success("删除成功", success);
        } catch (RuntimeException e) {
            log.error("删除留言失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除留言失败: {}", e.getMessage(), e);
            return ApiResult.error("删除失败");
        }
    }

    @Operation(
        summary = "获取公开留言", 
        description = "获取所有公开的留言"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/public")
    public ApiResult<List<Message>> getPublicMessages() {
        try {
            List<Message> messages = messageService.getPublicMessages();
            return ApiResult.success(messages);
        } catch (Exception e) {
            log.error("获取公开留言失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }

    @Operation(
        summary = "按日期范围获取留言", 
        description = "获取指定日期范围内的留言"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/date-range")
    public ApiResult<List<Message>> getMessagesByDateRange(
            @Parameter(description = "开始日期(格式: yyyy-MM-dd'T'HH:mm:ss)", required = true, example = "2024-01-01T00:00:00") 
            @RequestParam LocalDateTime startDate, 
            @Parameter(description = "结束日期(格式: yyyy-MM-dd'T'HH:mm:ss)", required = true, example = "2024-12-31T23:59:59") 
            @RequestParam LocalDateTime endDate) {
        try {
            List<Message> messages = messageService.getMessagesByDateRange(startDate, endDate);
            return ApiResult.success(messages);
        } catch (Exception e) {
            log.error("按日期范围获取留言失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }

    @Operation(
        summary = "点赞留言", 
        description = "对指定的留言进行点赞"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "点赞成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "留言不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/{messageId}/like")
    public ApiResult<Message> likeMessage(
            @Parameter(description = "留言ID", required = true, example = "1") 
            @PathVariable Long messageId) {
        try {
            Message likedMessage = messageService.likeMessage(messageId);
            return ApiResult.success("点赞成功", likedMessage);
        } catch (RuntimeException e) {
            log.error("点赞留言失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("点赞留言失败: {}", e.getMessage(), e);
            return ApiResult.error("点赞失败");
        }
    }

    @Operation(
        summary = "取消点赞留言", 
        description = "取消对指定留言的点赞"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "取消点赞成功", 
            content = @Content(schema = @Schema(implementation = Message.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "留言不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/{messageId}/like")
    public ApiResult<Message> unlikeMessage(
            @Parameter(description = "留言ID", required = true, example = "1") 
            @PathVariable Long messageId) {
        try {
            Message unlikedMessage = messageService.unlikeMessage(messageId);
            return ApiResult.success("取消点赞成功", unlikedMessage);
        } catch (RuntimeException e) {
            log.error("取消点赞留言失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("取消点赞留言失败: {}", e.getMessage(), e);
            return ApiResult.error("取消点赞失败");
        }
    }
}