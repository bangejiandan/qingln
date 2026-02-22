package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import com.qinglu.common.PageResult;
import com.qinglu.entity.Anniversary;
import com.qinglu.service.AnniversaryService;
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

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 纪念日控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@RestController
@RequestMapping("/anniversaries")
@RequiredArgsConstructor
@Tag(name = "纪念日管理", description = "纪念日相关接口")
public class AnniversaryController {

    private final AnniversaryService anniversaryService;

    @Operation(
        summary = "获取用户的所有纪念日", 
        description = "根据用户ID获取该用户的所有纪念日列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Anniversary.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}")
    public ApiResult<List<Anniversary>> getAnniversariesByUserId(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId) {
        try {
            List<Anniversary> anniversaries = anniversaryService.getAnniversariesByUserId(userId);
            return ApiResult.success(anniversaries);
        } catch (Exception e) {
            log.error("获取用户纪念日失败: {}", e.getMessage(), e);
            return ApiResult.error("获取纪念日失败");
        }
    }
    
    @Operation(
        summary = "获取单个纪念日详情", 
        description = "根据用户ID和纪念日ID获取指定的纪念日详情"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Anniversary.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "纪念日不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/{anniversaryId}")
    public ApiResult<Anniversary> getAnniversary(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId,
            @Parameter(description = "纪念日ID", required = true, example = "1") 
            @PathVariable Long anniversaryId) {
        try {
            // 先检查用户是否拥有此纪念日
            Optional<Anniversary> anniversaryOpt = Optional.ofNullable(anniversaryService.getById(anniversaryId));
            if (!anniversaryOpt.isPresent()) {
                return ApiResult.notFound("纪念日不存在");
            }
            
            Anniversary anniversary = anniversaryOpt.get();
            if (!anniversary.getUserId().equals(userId)) {
                return ApiResult.unauthorized("无权限查看该纪念日");
            }
            
            return ApiResult.success(anniversary);
        } catch (Exception e) {
            log.error("获取纪念日详情失败: {}", e.getMessage(), e);
            return ApiResult.error("获取纪念日详情失败");
        }
    }

    @Operation(
        summary = "创建新纪念日", 
        description = "为指定用户创建新的纪念日"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "创建成功", 
            content = @Content(schema = @Schema(implementation = Anniversary.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/user/{userId}")
    public ApiResult<Anniversary> createAnniversary(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Valid @RequestBody Anniversary anniversary) {
        try {
            log.info("为用户ID={}创建新纪念日: {}", userId, anniversary.getTitle());
            Anniversary createdAnniversary = anniversaryService.createAnniversary(userId, anniversary);
            return ApiResult.success("创建成功", createdAnniversary);
        } catch (Exception e) {
            log.error("创建纪念日失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "更新纪念日", 
        description = "更新指定用户的指定纪念日信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "更新成功", 
            content = @Content(schema = @Schema(implementation = Anniversary.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "纪念日不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/user/{userId}/{anniversaryId}")
    public ApiResult<Anniversary> updateAnniversary(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "纪念日ID", required = true, example = "1") 
            @PathVariable Long anniversaryId, 
            @Valid @RequestBody Anniversary anniversary) {
        try {
            Anniversary updatedAnniversary = anniversaryService.updateAnniversary(userId, anniversaryId, anniversary);
            return ApiResult.success("更新成功", updatedAnniversary);
        } catch (RuntimeException e) {
            log.error("更新纪念日失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("更新纪念日失败: {}", e.getMessage(), e);
            return ApiResult.error("更新失败");
        }
    }

    @Operation(
        summary = "删除纪念日", 
        description = "删除指定用户的指定纪念日"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或无权限",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "纪念日不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/user/{userId}/{anniversaryId}")
    public ApiResult<Boolean> deleteAnniversary(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "纪念日ID", required = true, example = "1") 
            @PathVariable Long anniversaryId) {
        try {
            boolean success = anniversaryService.deleteAnniversary(userId, anniversaryId);
            return ApiResult.success("删除成功", success);
        } catch (RuntimeException e) {
            log.error("删除纪念日失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            } else if (e.getMessage().contains("无权限")) {
                return ApiResult.unauthorized(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除纪念日失败: {}", e.getMessage(), e);
            return ApiResult.error("删除失败");
        }
    }

    @Operation(
        summary = "按日期范围查询纪念日", 
        description = "查询指定用户在指定日期范围内的纪念日"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功", 
            content = @Content(schema = @Schema(implementation = Anniversary.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/date-range")
    public ApiResult<List<Anniversary>> getAnniversariesByDateRange(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "开始日期(格式: yyyy-MM-dd)", required = true, example = "2024-01-01") 
            @RequestParam LocalDate startDate, 
            @Parameter(description = "结束日期(格式: yyyy-MM-dd)", required = true, example = "2024-12-31") 
            @RequestParam LocalDate endDate) {
        try {
            List<Anniversary> anniversaries = anniversaryService.getAnniversariesByDateRange(userId, startDate, endDate);
            return ApiResult.success(anniversaries);
        } catch (Exception e) {
            log.error("按日期范围查询纪念日失败: {}", e.getMessage(), e);
            return ApiResult.error("查询失败");
        }
    }

    @Operation(
        summary = "获取即将到来的纪念日", 
        description = "查询指定用户在未来指定天数内的纪念日"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功", 
            content = @Content(schema = @Schema(implementation = Anniversary.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/upcoming")
    public ApiResult<List<Anniversary>> getUpcomingAnniversaries(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @Parameter(description = "未来天数", required = true, example = "30") 
            @RequestParam int days) {
        try {
            List<Anniversary> anniversaries = anniversaryService.getUpcomingAnniversaries(userId, days);
            return ApiResult.success(anniversaries);
        } catch (Exception e) {
            log.error("获取即将到来的纪念日失败: {}", e.getMessage(), e);
            return ApiResult.error("查询失败");
        }
    }
    
    @Operation(
        summary = "分页获取用户的纪念日", 
        description = "根据用户ID分页获取该用户的纪念日列表"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = PageResult.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/{userId}/page")
    public ApiResult<PageResult<Anniversary>> getAnniversariesByUserIdWithPage(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId,
            @Parameter(description = "页码，默认为1", example = "1")
            @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页数量，默认为10", example = "10")
            @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            log.info("分页获取用户ID={}的纪念日，页码={}，每页数量={}", userId, pageNum, pageSize);
            List<Anniversary> anniversaries = anniversaryService.getAnniversariesByUserIdWithPage(userId, pageNum, pageSize);
            long total = anniversaryService.getAnniversariesCountByUserId(userId);
            PageResult<Anniversary> result = PageResult.build(anniversaries, pageNum, pageSize, total);
            return ApiResult.success(result);
        } catch (Exception e) {
            log.error("分页获取用户纪念日失败: {}", e.getMessage(), e);
            return ApiResult.error("获取纪念日失败");
        }
    }
}