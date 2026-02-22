package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 回复实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "replies")
@TableName("replies")
public class Reply {

    /**
     * 回复ID
     */
    @Id
    @TableId(type = IdType.AUTO)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 留言ID
     */
    @NotNull(message = "留言ID不能为空")
    @Column(name = "message_id", nullable = false)
    private Long messageId;

    /**
     * 回复者用户ID
     */
    @NotNull(message = "回复者用户ID不能为空")
    @Column(name = "sender_id", nullable = false)
    private Long senderId;

    /**
     * 被回复者用户ID (可为空，表示回复留言本身)
     */
    @Column(name = "reply_to_id")
    private Long replyToId;

    /**
     * 回复内容
     */
    @NotBlank(message = "回复内容不能为空")
    @Column(nullable = false, length = 500)
    private String content;

    /**
     * 点赞数
     */
    @Column(name = "like_count", columnDefinition = "INT DEFAULT 0")
    private Integer likeCount;

    /**
     * 回复状态 (0: 正常, 1: 隐藏, 2: 删除)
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