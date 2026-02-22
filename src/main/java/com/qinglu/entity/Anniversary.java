package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 纪念日实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "anniversaries")
@TableName("anniversaries")
public class Anniversary {

    /**
     * 纪念日ID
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
     * 纪念日标题
     */
    @NotBlank(message = "纪念日标题不能为空")
    @Column(nullable = false, length = 100)
    private String title;

    /**
     * 纪念日描述
     */
    @Column(length = 500)
    private String description;

    /**
     * 纪念日日期
     */
    @NotNull(message = "纪念日日期不能为空")
    @Column(nullable = false)
    private LocalDate date;

    /**
     * 是否重复 (0: 不重复, 1: 每年重复)
     */
    @Column(name = "is_recurring", columnDefinition = "TINYINT DEFAULT 0")
    private Boolean isRecurring;

    /**
     * 纪念日类型 (1: 相识日, 2: 恋爱日, 3: 结婚日, 4: 生日, 5: 其他)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 5")
    private Integer type;

    /**
     * 重要程度 (1: 普通, 2: 重要, 3: 非常重要)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 1")
    private Integer importance;

    /**
     * 纪念日图片URL
     */
    @Column(name = "image_url", length = 500)
    private String imageUrl;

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