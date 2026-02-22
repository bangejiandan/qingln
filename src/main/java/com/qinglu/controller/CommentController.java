package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import com.qinglu.entity.Comment;
import com.qinglu.service.CommentService;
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

/**
 * 评论控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
@Tag(name = "评论管理", description = "评论相关接口")
public class CommentController {

    private final CommentService commentService;

    @Operation(
        summary = "获取爱情故事的评论列表", 
        description = "根据故事ID获取评论列表，可选择指定父评论ID获取回复列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/story/{storyId}")
    public ApiResult<List<Comment>> getCommentsByStoryId(
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId, 
            @Parameter(description = "父评论ID，0表示查询一级评论", required = false, example = "0") 
            @RequestParam(required = false, defaultValue = "0") Long parentId) {
        try {
            List<Comment> comments = commentService.getCommentsByStoryId(storyId, parentId);
            return ApiResult.success(comments);
        } catch (Exception e) {
            log.error("获取评论列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取评论列表失败");
        }
    }

    @Operation(
        summary = "获取用户的评论列表", 
        description = "根据用户ID获取该用户发表的所有评论"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}")
    public ApiResult<List<Comment>> getCommentsByUserId(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId) {
        try {
            List<Comment> comments = commentService.getCommentsByUserId(userId);
            return ApiResult.success(comments);
        } catch (Exception e) {
            log.error("获取用户评论列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取用户评论列表失败");
        }
    }

    @Operation(
        summary = "创建评论", 
        description = "为指定爱情故事创建评论或回复"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "创建成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/user/{userId}")
    public ApiResult<Comment> createComment(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Valid @RequestBody Comment comment) {
        try {
            Comment createdComment = commentService.createComment(userId, comment);
            return ApiResult.success("创建评论成功", createdComment);
        } catch (Exception e) {
            log.error("创建评论失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "删除评论", 
        description = "删除用户自己发表的评论"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "评论不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/user/{userId}/{commentId}")
    public ApiResult<Boolean> deleteComment(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "评论ID", required = true, example = "1") 
            @PathVariable Long commentId) {
        try {
            boolean success = commentService.deleteComment(userId, commentId);
            return ApiResult.success("删除评论成功", success);
        } catch (RuntimeException e) {
            log.error("删除评论失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除评论失败: {}", e.getMessage(), e);
            return ApiResult.error("删除评论失败");
        }
    }

    @Operation(
        summary = "点赞评论", 
        description = "为指定评论点赞"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "点赞成功", 
            content = @Content(schema = @Schema(implementation = Integer.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "评论不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/{commentId}/like")
    public ApiResult<Integer> likeComment(
            @Parameter(description = "评论ID", required = true, example = "1") 
            @PathVariable Long commentId) {
        try {
            int likesCount = commentService.likeComment(commentId);
            return ApiResult.success("点赞成功", likesCount);
        } catch (RuntimeException e) {
            log.error("点赞评论失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("点赞评论失败: {}", e.getMessage(), e);
            return ApiResult.error("点赞失败");
        }
    }

    @Operation(
        summary = "取消点赞评论", 
        description = "取消对指定评论的点赞"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "取消点赞成功", 
            content = @Content(schema = @Schema(implementation = Integer.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "评论不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/{commentId}/unlike")
    public ApiResult<Integer> unlikeComment(
            @Parameter(description = "评论ID", required = true, example = "1") 
            @PathVariable Long commentId) {
        try {
            int likesCount = commentService.unlikeComment(commentId);
            return ApiResult.success("取消点赞成功", likesCount);
        } catch (RuntimeException e) {
            log.error("取消点赞评论失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("取消点赞评论失败: {}", e.getMessage(), e);
            return ApiResult.error("取消点赞失败");
        }
    }

    @Operation(
        summary = "获取评论详情", 
        description = "根据评论ID获取评论详情"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "404", description = "评论不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/{commentId}")
    public ApiResult<Comment> getCommentDetail(
            @Parameter(description = "评论ID", required = true, example = "1") 
            @PathVariable Long commentId) {
        try {
            Comment comment = commentService.getCommentDetail(commentId);
            return ApiResult.success(comment);
        } catch (RuntimeException e) {
            log.error("获取评论详情失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("获取评论详情失败: {}", e.getMessage(), e);
            return ApiResult.error("获取评论详情失败");
        }
    }

    @Operation(
        summary = "根据状态获取评论", 
        description = "根据故事ID和评论状态获取评论列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/story/{storyId}/status")
    public ApiResult<List<Comment>> getCommentsByStatus(
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId, 
            @Parameter(description = "评论状态", required = true, example = "0") 
            @RequestParam Integer status) {
        try {
            List<Comment> comments = commentService.getCommentsByStatus(storyId, status);
            return ApiResult.success(comments);
        } catch (Exception e) {
            log.error("获取评论列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取评论列表失败");
        }
    }

    @Operation(
        summary = "获取热门评论", 
        description = "获取指定故事的热门评论（按点赞数排序）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/story/{storyId}/hot")
    public ApiResult<List<Comment>> getHotComments(
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId, 
            @Parameter(description = "父评论ID，0表示一级评论", required = false, example = "0") 
            @RequestParam(required = false, defaultValue = "0") Long parentId, 
            @Parameter(description = "限制数量", required = true, example = "10") 
            @RequestParam Integer limit) {
        try {
            List<Comment> comments = commentService.getHotComments(storyId, parentId, limit);
            return ApiResult.success(comments);
        } catch (Exception e) {
            log.error("获取热门评论失败: {}", e.getMessage(), e);
            return ApiResult.error("获取热门评论失败");
        }
    }

    @Operation(
        summary = "根据日期范围获取评论", 
        description = "获取指定故事在指定日期范围内的评论"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/story/{storyId}/date-range")
    public ApiResult<List<Comment>> getCommentsByDateRange(
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId, 
            @Parameter(description = "开始日期时间", required = true, example = "2024-01-01T00:00:00") 
            @RequestParam LocalDateTime startDate, 
            @Parameter(description = "结束日期时间", required = true, example = "2024-12-31T23:59:59") 
            @RequestParam LocalDateTime endDate) {
        try {
            List<Comment> comments = commentService.getCommentsByDateRange(storyId, startDate, endDate);
            return ApiResult.success(comments);
        } catch (Exception e) {
            log.error("获取评论列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取评论列表失败");
        }
    }

    @Operation(
        summary = "置顶评论", 
        description = "将指定评论置顶（通常只有故事作者可以操作）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "置顶成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "评论不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{commentId}/top")
    public ApiResult<Comment> topComment(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "评论ID", required = true, example = "1") 
            @PathVariable Long commentId) {
        try {
            Comment comment = commentService.topComment(userId, commentId);
            return ApiResult.success("置顶成功", comment);
        } catch (RuntimeException e) {
            log.error("置顶评论失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("置顶评论失败: {}", e.getMessage(), e);
            return ApiResult.error("置顶失败");
        }
    }

    @Operation(
        summary = "取消置顶评论", 
        description = "取消指定评论的置顶状态（通常只有故事作者可以操作）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "取消置顶成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "评论不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{commentId}/untop")
    public ApiResult<Comment> untopComment(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "评论ID", required = true, example = "1") 
            @PathVariable Long commentId) {
        try {
            Comment comment = commentService.untopComment(userId, commentId);
            return ApiResult.success("取消置顶成功", comment);
        } catch (RuntimeException e) {
            log.error("取消置顶评论失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("取消置顶评论失败: {}", e.getMessage(), e);
            return ApiResult.error("取消置顶失败");
        }
    }

    @Operation(
        summary = "获取评论的回复列表", 
        description = "获取指定评论的所有回复"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Comment.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/{commentId}/replies")
    public ApiResult<List<Comment>> getReplies(
            @Parameter(description = "评论ID", required = true, example = "1") 
            @PathVariable Long commentId) {
        try {
            List<Comment> replies = commentService.getReplies(commentId);
            return ApiResult.success(replies);
        } catch (Exception e) {
            log.error("获取回复列表失败: {}", e.getMessage(), e);
            return ApiResult.error("获取回复列表失败");
        }
    }
}