package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import com.qinglu.entity.Countdown;
import com.qinglu.service.CountdownService;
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
import java.util.Optional;

/**
 * 倒计时控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@RestController
@RequestMapping("/countdowns")
@RequiredArgsConstructor
@Tag(name = "倒计时管理", description = "倒计时相关接口")
public class CountdownController {

    private final CountdownService countdownService;

    @Operation(
        summary = "获取用户的所有倒计时", 
        description = "根据用户ID获取该用户的所有倒计时列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}")
    public ApiResult<List<Countdown>> getCountdownsByUserId(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId) {
        try {
            List<Countdown> countdowns = countdownService.getCountdownsByUserId(userId);
            return ApiResult.success(countdowns);
        } catch (Exception e) {
            log.error("获取用户倒计时失败: {}", e.getMessage(), e);
            return ApiResult.error("获取倒计时失败");
        }
    }
    
    @Operation(
        summary = "获取单个倒计时详情", 
        description = "根据用户ID和倒计时ID获取指定的倒计时详情"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "倒计时不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/{countdownId}")
    public ApiResult<Countdown> getCountdown(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "倒计时ID", required = true, example = "1") 
            @PathVariable Long countdownId) {
        try {
            // 先检查用户是否拥有此倒计时
            Optional<Countdown> countdownOpt = Optional.ofNullable(countdownService.getById(countdownId));
            if (!countdownOpt.isPresent()) {
                return ApiResult.notFound("倒计时不存在");
            }
            
            Countdown countdown = countdownOpt.get();
            if (!countdown.getUserId().equals(userId)) {
                return ApiResult.unauthorized("无权限查看该倒计时");
            }
            
            return ApiResult.success(countdown);
        } catch (Exception e) {
            log.error("获取倒计时详情失败: {}", e.getMessage(), e);
            return ApiResult.error("获取倒计时详情失败");
        }
    }

    @Operation(
        summary = "创建新倒计时", 
        description = "为指定用户创建新的倒计时"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "创建成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/user/{userId}")
    public ApiResult<Countdown> createCountdown(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Valid @RequestBody Countdown countdown) {
        try {
            Countdown createdCountdown = countdownService.createCountdown(userId, countdown);
            return ApiResult.success("创建成功", createdCountdown);
        } catch (Exception e) {
            log.error("创建倒计时失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "更新倒计时", 
        description = "更新指定用户的指定倒计时信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "更新成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "倒计时不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{countdownId}")
    public ApiResult<Countdown> updateCountdown(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "倒计时ID", required = true, example = "1") 
            @PathVariable Long countdownId, 
            @Valid @RequestBody Countdown countdown) {
        try {
            Countdown updatedCountdown = countdownService.updateCountdown(userId, countdownId, countdown);
            return ApiResult.success("更新成功", updatedCountdown);
        } catch (RuntimeException e) {
            log.error("更新倒计时失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("更新倒计时失败: {}", e.getMessage(), e);
            return ApiResult.error("更新失败");
        }
    }

    @Operation(
        summary = "删除倒计时", 
        description = "删除指定用户的指定倒计时"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "倒计时不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/user/{userId}/{countdownId}")
    public ApiResult<Boolean> deleteCountdown(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "倒计时ID", required = true, example = "1") 
            @PathVariable Long countdownId) {
        try {
            boolean success = countdownService.deleteCountdown(userId, countdownId);
            return ApiResult.success("删除成功", success);
        } catch (RuntimeException e) {
            log.error("删除倒计时失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除倒计时失败: {}", e.getMessage(), e);
            return ApiResult.error("删除失败");
        }
    }

    @Operation(
        summary = "按日期范围查询倒计时", 
        description = "查询指定用户在指定日期范围内的倒计时"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/date-range")
    public ApiResult<List<Countdown>> getCountdownsByDateRange(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "开始日期时间", required = true, example = "2024-01-01T00:00:00") 
            @RequestParam LocalDateTime startDate, 
            @Parameter(description = "结束日期时间", required = true, example = "2024-12-31T23:59:59") 
            @RequestParam LocalDateTime endDate) {
        try {
            List<Countdown> countdowns = countdownService.getCountdownsByDateRange(userId, startDate, endDate);
            return ApiResult.success(countdowns);
        } catch (Exception e) {
            log.error("按日期范围查询倒计时失败: {}", e.getMessage(), e);
            return ApiResult.error("查询失败");
        }
    }

    @Operation(
        summary = "获取即将到来的倒计时", 
        description = "获取指定用户在未来指定天数内的倒计时"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/upcoming")
    public ApiResult<List<Countdown>> getUpcomingCountdowns(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "未来天数", required = true, example = "7") 
            @RequestParam Integer days) {
        try {
            List<Countdown> countdowns = countdownService.getUpcomingCountdowns(userId, days);
            return ApiResult.success(countdowns);
        } catch (Exception e) {
            log.error("获取即将到来的倒计时失败: {}", e.getMessage(), e);
            return ApiResult.error("查询失败");
        }
    }

    @Operation(
        summary = "按类型查询倒计时", 
        description = "查询指定用户指定类型的倒计时"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/type")
    public ApiResult<List<Countdown>> getCountdownsByType(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "倒计时类型", required = true, example = "2") 
            @RequestParam Integer type) {
        try {
            List<Countdown> countdowns = countdownService.getCountdownsByType(userId, type);
            return ApiResult.success(countdowns);
        } catch (Exception e) {
            log.error("按类型查询倒计时失败: {}", e.getMessage(), e);
            return ApiResult.error("查询失败");
        }
    }

    @Operation(
        summary = "切换倒计时置顶状态", 
        description = "切换指定倒计时的置顶状态"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "切换成功", 
            content = @Content(schema = @Schema(implementation = Countdown.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "倒计时不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{countdownId}/toggle-top")
    public ApiResult<Countdown> toggleTopStatus(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "倒计时ID", required = true, example = "1") 
            @PathVariable Long countdownId) {
        try {
            Countdown countdown = countdownService.toggleTopStatus(userId, countdownId);
            return ApiResult.success("切换成功", countdown);
        } catch (RuntimeException e) {
            log.error("切换倒计时置顶状态失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("切换倒计时置顶状态失败: {}", e.getMessage(), e);
            return ApiResult.error("切换失败");
        }
    }

    @Operation(
        summary = "计算倒计时剩余时间", 
        description = "计算指定倒计时的剩余时间（秒）"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "计算成功", 
            content = @Content(schema = @Schema(implementation = Long.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "倒计时不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/{countdownId}/remaining-time")
    public ApiResult<Long> calculateRemainingTime(
            @Parameter(description = "倒计时ID", required = true, example = "1") 
            @PathVariable Long countdownId) {
        try {
            long remainingTime = countdownService.calculateRemainingTime(countdownId);
            return ApiResult.success(remainingTime);
        } catch (RuntimeException e) {
            log.error("计算倒计时剩余时间失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("计算倒计时剩余时间失败: {}", e.getMessage(), e);
            return ApiResult.error("计算失败");
        }
    }
}