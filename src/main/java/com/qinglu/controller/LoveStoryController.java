package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import com.qinglu.entity.LoveStory;
import com.qinglu.service.LoveStoryService;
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
 * 爱情故事控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@RestController
@RequestMapping("/stories")
@RequiredArgsConstructor
@Tag(name = "爱情故事管理", description = "爱情故事相关接口")
public class LoveStoryController {

    private final LoveStoryService loveStoryService;

    @Operation(
        summary = "获取用户的所有爱情故事", 
        description = "根据用户ID获取该用户的所有爱情故事列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}")
    public ApiResult<List<LoveStory>> getStoriesByUserId(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId) {
        try {
            List<LoveStory> stories = loveStoryService.getStoriesByUserId(userId);
            return ApiResult.success(stories);
        } catch (Exception e) {
            log.error("获取用户爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("获取爱情故事失败");
        }
    }

    @Operation(
        summary = "获取爱情故事详情", 
        description = "根据故事ID获取故事详情，同时增加浏览量"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "404", description = "爱情故事不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/{storyId}")
    public ApiResult<LoveStory> getStoryDetail(
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId) {
        try {
            LoveStory story = loveStoryService.getStoryDetail(storyId);
            return ApiResult.success(story);
        } catch (RuntimeException e) {
            log.error("获取爱情故事详情失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("获取爱情故事详情失败: {}", e.getMessage(), e);
            return ApiResult.error("获取爱情故事详情失败");
        }
    }

    @Operation(
        summary = "创建爱情故事", 
        description = "为指定用户创建新的爱情故事"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "创建成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/user/{userId}")
    public ApiResult<LoveStory> createStory(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Valid @RequestBody LoveStory loveStory) {
        try {
            LoveStory createdStory = loveStoryService.createStory(userId, loveStory);
            return ApiResult.success("创建成功", createdStory);
        } catch (Exception e) {
            log.error("创建爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "更新爱情故事", 
        description = "更新指定用户的指定爱情故事信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "更新成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "爱情故事不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{storyId}")
    public ApiResult<LoveStory> updateStory(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId, 
            @Valid @RequestBody LoveStory loveStory) {
        try {
            LoveStory updatedStory = loveStoryService.updateStory(userId, storyId, loveStory);
            return ApiResult.success("更新成功", updatedStory);
        } catch (RuntimeException e) {
            log.error("更新爱情故事失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("更新爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("更新失败");
        }
    }

    @Operation(
        summary = "删除爱情故事", 
        description = "删除指定用户的指定爱情故事"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "爱情故事不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/user/{userId}/{storyId}")
    public ApiResult<Boolean> deleteStory(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId) {
        try {
            boolean success = loveStoryService.deleteStory(userId, storyId);
            return ApiResult.success("删除成功", success);
        } catch (RuntimeException e) {
            log.error("删除爱情故事失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("删除失败");
        }
    }

    @Operation(
        summary = "根据类型获取爱情故事", 
        description = "根据用户ID和故事类型获取爱情故事列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/type")
    public ApiResult<List<LoveStory>> getStoriesByType(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "故事类型", required = true, example = "1") 
            @RequestParam Integer storyType) {
        try {
            List<LoveStory> stories = loveStoryService.getStoriesByType(userId, storyType);
            return ApiResult.success(stories);
        } catch (Exception e) {
            log.error("获取爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("获取爱情故事失败");
        }
    }

    @Operation(
        summary = "根据日期范围获取爱情故事", 
        description = "根据用户ID和日期范围获取爱情故事列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/date-range")
    public ApiResult<List<LoveStory>> getStoriesByDateRange(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "开始日期时间", required = true, example = "2024-01-01T00:00:00") 
            @RequestParam LocalDateTime startDate, 
            @Parameter(description = "结束日期时间", required = true, example = "2024-12-31T23:59:59") 
            @RequestParam LocalDateTime endDate) {
        try {
            List<LoveStory> stories = loveStoryService.getStoriesByDateRange(userId, startDate, endDate);
            return ApiResult.success(stories);
        } catch (Exception e) {
            log.error("获取爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("获取爱情故事失败");
        }
    }

    @Operation(
        summary = "根据标签获取爱情故事", 
        description = "根据用户ID和标签获取爱情故事列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/tag")
    public ApiResult<List<LoveStory>> getStoriesByTag(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "标签", required = true, example = "纪念日") 
            @RequestParam String tag) {
        try {
            List<LoveStory> stories = loveStoryService.getStoriesByTag(userId, tag);
            return ApiResult.success(stories);
        } catch (Exception e) {
            log.error("获取爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("获取爱情故事失败");
        }
    }

    @Operation(
        summary = "点赞爱情故事", 
        description = "为指定爱情故事增加点赞数"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "点赞成功", 
            content = @Content(schema = @Schema(implementation = Integer.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "爱情故事不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/{storyId}/like")
    public ApiResult<Integer> likeStory(
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId) {
        try {
            int likesCount = loveStoryService.incrementLikesCount(storyId);
            return ApiResult.success("点赞成功", likesCount);
        } catch (RuntimeException e) {
            log.error("点赞爱情故事失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("点赞爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("点赞失败");
        }
    }

    @Operation(
        summary = "获取热门爱情故事", 
        description = "获取指定用户的热门爱情故事（按点赞数排序）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/hot")
    public ApiResult<List<LoveStory>> getHotStories(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "限制数量", required = true, example = "10") 
            @RequestParam Integer limit) {
        try {
            List<LoveStory> stories = loveStoryService.getHotStories(userId, limit);
            return ApiResult.success(stories);
        } catch (Exception e) {
            log.error("获取热门爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("获取热门爱情故事失败");
        }
    }

    @Operation(
        summary = "搜索爱情故事", 
        description = "根据关键词搜索用户的爱情故事"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "搜索成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/search")
    public ApiResult<List<LoveStory>> searchStories(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "搜索关键词", required = true, example = "约会") 
            @RequestParam String keyword) {
        try {
            List<LoveStory> stories = loveStoryService.searchStories(userId, keyword);
            return ApiResult.success(stories);
        } catch (Exception e) {
            log.error("搜索爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("搜索爱情故事失败");
        }
    }

    @Operation(
        summary = "获取公开的爱情故事", 
        description = "获取系统中公开的爱情故事列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/public")
    public ApiResult<List<LoveStory>> getPublicStories(
            @Parameter(description = "限制数量", required = true, example = "10") 
            @RequestParam Integer limit, 
            @Parameter(description = "偏移量", required = true, example = "0") 
            @RequestParam Integer offset) {
        try {
            List<LoveStory> stories = loveStoryService.getPublicStories(limit, offset);
            return ApiResult.success(stories);
        } catch (Exception e) {
            log.error("获取公开爱情故事失败: {}", e.getMessage(), e);
            return ApiResult.error("获取公开爱情故事失败");
        }
    }

    @Operation(
        summary = "切换爱情故事公开状态", 
        description = "切换指定爱情故事的公开/私有状态"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "切换成功", 
            content = @Content(schema = @Schema(implementation = LoveStory.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "爱情故事不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{storyId}/toggle-public")
    public ApiResult<LoveStory> togglePublicStatus(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "爱情故事ID", required = true, example = "1") 
            @PathVariable Long storyId) {
        try {
            LoveStory story = loveStoryService.togglePublicStatus(userId, storyId);
            return ApiResult.success("状态切换成功", story);
        } catch (RuntimeException e) {
            log.error("切换爱情故事公开状态失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("切换爱情故事公开状态失败: {}", e.getMessage(), e);
            return ApiResult.error("切换失败");
        }
    }
}