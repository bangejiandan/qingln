package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 留言实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "messages")
@TableName("messages")
public class Message {

    /**
     * 留言ID
     */
    @Id
    @TableId(type = IdType.AUTO)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 发送者用户ID
     */
    @NotNull(message = "发送者用户ID不能为空")
    @Column(name = "sender_id", nullable = false)
    private Long senderId;

    /**
     * 接收者用户ID (可为空，表示公开留言)
     */
    @Column(name = "receiver_id")
    private Long receiverId;

    /**
     * 留言内容
     */
    @NotBlank(message = "留言内容不能为空")
    @Column(nullable = false, length = 1000)
    private String content;

    /**
     * 留言类型 (1: 公开留言, 2: 私密留言, 3: 系统消息)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 1")
    private Integer type;

    /**
     * 点赞数
     */
    @Column(name = "like_count", columnDefinition = "INT DEFAULT 0")
    private Integer likeCount;

    /**
     * 回复数
     */
    @Column(name = "reply_count", columnDefinition = "INT DEFAULT 0")
    private Integer replyCount;

    /**
     * 留言图片URLs (JSON格式存储)
     */
    @Column(name = "image_urls", length = 2000)
    private String imageUrls;

    /**
     * 留言状态 (0: 正常, 1: 隐藏, 2: 删除)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 0")
    private Integer status;

    /**
     * 是否置顶 (0: 普通, 1: 置顶)
     */
    @Column(name = "is_pinned", columnDefinition = "TINYINT DEFAULT 0")
    private Boolean isPinned;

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