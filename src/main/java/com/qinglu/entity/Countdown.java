package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 倒计时实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "countdowns")
@TableName("countdowns")
public class Countdown {

    /**
     * 倒计时ID
     */
    @Id
    @TableId(type = IdType.AUTO)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    @Column(name = "user_id", nullable = false)
    private Long userId;

    /**
     * 倒计时标题
     */
    @NotBlank(message = "倒计时标题不能为空")
    @Column(nullable = false, length = 100)
    private String title;

    /**
     * 倒计时描述
     */
    @Column(length = 500)
    private String description;

    /**
     * 目标日期时间
     */
    @NotNull(message = "目标日期时间不能为空")
    @Column(name = "target_time", nullable = false)
    private LocalDateTime targetTime;

    /**
     * 倒计时类型 (1: 生日, 2: 纪念日, 3: 特殊节日, 4: 其他)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 4")
    private Integer type;

    /**
     * 重要程度 (1: 普通, 2: 重要, 3: 非常重要)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 1")
    private Integer importance;

    /**
     * 是否启用提醒 (0: 不提醒, 1: 提醒)
     */
    @Column(name = "reminder_enabled", columnDefinition = "TINYINT DEFAULT 1")
    private Boolean reminderEnabled;

    /**
     * 提醒提前天数
     */
    @Column(name = "reminder_days", columnDefinition = "INT DEFAULT 1")
    private Integer reminderDays;

    /**
     * 倒计时图片URL
     */
    @Column(name = "image_url", length = 500)
    private String imageUrl;

    /**
     * 是否置顶 (0: 不置顶, 1: 置顶)
     */
    @Column(name = "is_top", columnDefinition = "TINYINT DEFAULT 0")
    private Boolean isTop;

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