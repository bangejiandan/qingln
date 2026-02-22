package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "users")
@TableName("users")
public class User {

    /**
     * 用户ID
     */
    @Id
    @TableId(type = IdType.AUTO)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 20, message = "用户名长度必须在3-20之间")
    @Column(nullable = false, unique = true, length = 20)
    private String username;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 100, message = "密码长度必须在6-100之间")
    @Column(nullable = false, length = 100)
    private String password;

    /**
     * 邮箱
     */
    @Email(message = "邮箱格式不正确")
    @Column(unique = true, length = 50)
    private String email;

    /**
     * 头像URL
     */
    @Column(length = 500)
    private String avatar;

    /**
     * 昵称
     */
    @Column(length = 30)
    private String nickname;

    /**
     * 手机号
     */
    @Column(length = 15)
    private String phone;

    /**
     * 性别 (0: 未知, 1: 男, 2: 女)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 0")
    private Integer gender;

    /**
     * 用户状态 (0: 正常, 1: 禁用)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 0")
    private Integer status;

    /**
     * 是否删除 (0: 未删除, 1: 已删除)
     */
    @TableLogic
    @Column(columnDefinition = "TINYINT DEFAULT 0")
    private Integer deleted;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}