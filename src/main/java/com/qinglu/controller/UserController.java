package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import com.qinglu.dto.request.LoginRequest;
import com.qinglu.dto.request.RegisterRequest;
import com.qinglu.dto.request.UpdateUserRequest;
import com.qinglu.dto.response.LoginResponse;
import com.qinglu.dto.response.UserResponse;
import com.qinglu.service.UserService;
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

/**
 * 用户控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "用户管理", description = "用户相关接口")
public class UserController {

    private final UserService userService;

    @Operation(
        summary = "用户注册", 
        description = "新用户注册接口，需要提供用户名、密码、确认密码和邮箱信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "注册成功", 
            content = @Content(schema = @Schema(implementation = UserResponse.class))),
        @ApiResponse(responseCode = "400", description = "参数错误或用户名/邮箱已存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/register")
    public ApiResult<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        try {
            UserResponse userResponse = userService.register(request);
            return ApiResult.success("注册成功", userResponse);
        } catch (Exception e) {
            log.error("用户注册失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "用户登录", 
        description = "用户登录接口，支持用户名或邮箱登录，成功后返回JWT令牌"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "登录成功", 
            content = @Content(schema = @Schema(implementation = LoginResponse.class))),
        @ApiResponse(responseCode = "401", description = "用户名或密码错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/login")
    public ApiResult<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            LoginResponse loginResponse = userService.login(request);
            return ApiResult.success("登录成功", loginResponse);
        } catch (Exception e) {
            log.error("用户登录失败: {}", e.getMessage(), e);
            return ApiResult.unauthorized(e.getMessage());
        }
    }

    @Operation(
        summary = "获取用户信息", 
        description = "根据用户ID获取用户详细信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = UserResponse.class))),
        @ApiResponse(responseCode = "404", description = "用户不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/{userId}")
    public ApiResult<UserResponse> getUserInfo(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId) {
        try {
            com.qinglu.entity.User user = userService.getById(userId);
            if (user == null) {
                return ApiResult.notFound("用户不存在");
            }
            
            UserResponse userResponse = UserResponse.builder()
                    .id(user.getId())
                    .username(user.getUsername())
                    .email(user.getEmail())
                    .avatar(user.getAvatar())
                    .nickname(user.getNickname())
                    .phone(user.getPhone())
                    .gender(user.getGender())
                    .status(user.getStatus())
                    .createdAt(user.getCreatedAt())
                    .updatedAt(user.getUpdatedAt())
                    .build();
            
            return ApiResult.success(userResponse);
        } catch (Exception e) {
            log.error("获取用户信息失败: {}", e.getMessage(), e);
            return ApiResult.error("获取用户信息失败");
        }
    }

    @Operation(summary = "更新用户信息", description = "更新用户基本信息")
    @PutMapping("/{userId}")
    public ApiResult<UserResponse> updateUser(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @PathVariable Long userId, 
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "用户信息更新数据", required = true
            )
            @Valid @RequestBody UpdateUserRequest request) {
        try {
            UserResponse userResponse = userService.updateUser(userId, request);
            return ApiResult.success("更新成功", userResponse);
        } catch (Exception e) {
            log.error("更新用户信息失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(summary = "修改密码", description = "用户修改密码")
    @PutMapping("/{userId}/password")
    public ApiResult<Void> changePassword(@PathVariable Long userId,
                                        @RequestParam String oldPassword,
                                        @RequestParam String newPassword) {
        try {
            boolean success = userService.changePassword(userId, oldPassword, newPassword);
            if (success) {
                return ApiResult.success("密码修改成功");
            } else {
                return ApiResult.error("密码修改失败");
            }
        } catch (Exception e) {
            log.error("修改密码失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(summary = "上传头像", description = "用户上传头像")
    @PutMapping("/{userId}/avatar")
    public ApiResult<UserResponse> uploadAvatar(@PathVariable Long userId,
                                              @RequestParam String avatarUrl) {
        try {
            UserResponse userResponse = userService.uploadAvatar(userId, avatarUrl);
            return ApiResult.success("头像上传成功", userResponse);
        } catch (Exception e) {
            log.error("上传头像失败: {}", e.getMessage(), e);
            return ApiResult.error(e.getMessage());
        }
    }

    @Operation(summary = "检查用户名是否可用", description = "检查用户名是否已被使用")
    @GetMapping("/check-username")
    public ApiResult<Boolean> checkUsername(@RequestParam String username) {
        try {
            com.qinglu.entity.User user = userService.findByUsername(username);
            return ApiResult.success(user == null); // true表示可用，false表示已被使用
        } catch (Exception e) {
            log.error("检查用户名失败: {}", e.getMessage(), e);
            return ApiResult.error("检查失败");
        }
    }

    @Operation(summary = "检查邮箱是否可用", description = "检查邮箱是否已被使用")
    @GetMapping("/check-email")
    public ApiResult<Boolean> checkEmail(@RequestParam String email) {
        try {
            com.qinglu.entity.User user = userService.findByEmail(email);
            return ApiResult.success(user == null); // true表示可用，false表示已被使用
        } catch (Exception e) {
            log.error("检查邮箱失败: {}", e.getMessage(), e);
            return ApiResult.error("检查失败");
        }
    }
}