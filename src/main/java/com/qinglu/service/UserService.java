package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.User;
import com.qinglu.dto.request.LoginRequest;
import com.qinglu.dto.request.RegisterRequest;
import com.qinglu.dto.request.UpdateUserRequest;
import com.qinglu.dto.response.LoginResponse;
import com.qinglu.dto.response.UserResponse;

/**
 * 用户服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     * 
     * @param request 注册请求
     * @return 用户信息
     */
    UserResponse register(RegisterRequest request);

    /**
     * 用户登录
     * 
     * @param request 登录请求
     * @return 登录响应 (包含token)
     */
    LoginResponse login(LoginRequest request);

    /**
     * 根据用户名查询用户
     * 
     * @param username 用户名
     * @return 用户信息
     */
    User findByUsername(String username);

    /**
     * 根据邮箱查询用户
     * 
     * @param email 邮箱
     * @return 用户信息
     */
    User findByEmail(String email);

    /**
     * 更新用户信息
     * 
     * @param userId 用户ID
     * @param request 更新请求
     * @return 用户信息
     */
    UserResponse updateUser(Long userId, UpdateUserRequest request);

    /**
     * 更改密码
     * 
     * @param userId 用户ID
     * @param oldPassword 原密码
     * @param newPassword 新密码
     * @return 是否成功
     */
    boolean changePassword(Long userId, String oldPassword, String newPassword);

    /**
     * 上传头像
     * 
     * @param userId 用户ID
     * @param avatarUrl 头像URL
     * @return 用户信息
     */
    UserResponse uploadAvatar(Long userId, String avatarUrl);

    /**
     * 禁用/启用用户
     * 
     * @param userId 用户ID
     * @param status 状态
     * @return 是否成功
     */
    boolean updateUserStatus(Long userId, Integer status);

    /**
     * 验证密码
     * 
     * @param rawPassword 原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    boolean verifyPassword(String rawPassword, String encodedPassword);
}