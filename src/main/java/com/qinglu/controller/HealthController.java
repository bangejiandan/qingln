package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 健康检查控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@RestController
@RequestMapping("/health")
@Tag(name = "系统健康检查", description = "系统状态检查相关接口")
public class HealthController {

    @Operation(
        summary = "系统健康检查", 
        description = "检查系统运行状态，无需认证即可访问"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "系统正常运行")
    })
    @GetMapping("/check")
    public ApiResult<Map<String, Object>> healthCheck() {
        Map<String, Object> healthInfo = new HashMap<>();
        healthInfo.put("status", "UP");
        healthInfo.put("service", "qinglu-backend");
        healthInfo.put("version", "1.0.0");
        healthInfo.put("timestamp", LocalDateTime.now());
        healthInfo.put("message", "🌿💕 青鹿情侣纪念册后端服务运行正常！");
        
        return ApiResult.success("系统运行正常", healthInfo);
    }

    @Operation(
        summary = "获取系统信息", 
        description = "获取系统详细信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功")
    })
    @GetMapping("/info")
    public ApiResult<Map<String, Object>> systemInfo() {
        Map<String, Object> systemInfo = new HashMap<>();
        systemInfo.put("java.version", System.getProperty("java.version"));
        systemInfo.put("os.name", System.getProperty("os.name"));
        systemInfo.put("os.version", System.getProperty("os.version"));
        systemInfo.put("server.time", LocalDateTime.now());
        
        return ApiResult.success("获取系统信息成功", systemInfo);
    }

    @Operation(
        summary = "Echo测试", 
        description = "Echo测试接口，返回传入的消息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Echo成功")
    })
    @GetMapping("/echo")
    public ApiResult<String> echo(
            @Parameter(description = "要回显的消息", required = true, example = "Hello Qinglu!")
            @RequestParam String message) {
        log.info("Echo test with message: {}", message);
        return ApiResult.success("Echo成功", "Echo: " + message);
    }
}