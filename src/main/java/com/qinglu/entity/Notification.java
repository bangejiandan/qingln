package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 通知实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "notification")
public class Notification {

    /**
     * 通知ID，主键
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @TableId(type = IdType.AUTO)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 接收通知的用户ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;

    /**
     * 发送通知的用户ID，可为空（系统通知）
     */
    @Column(name = "sender_id")
    private Long senderId;

    /**
     * 通知类型
     * 0: 系统通知
     * 1: 点赞通知
     * 2: 评论通知
     * 3: 回复通知
     * 4: 关注通知
     * 5: 纪念日提醒
     */
    @Column(name = "type", nullable = false)
    private Integer type;

    /**
     * 通知内容
     */
    @Column(name = "content", nullable = false, length = 500)
    private String content;

    /**
     * 关联的实体ID（如评论ID、点赞ID等）
     */
    @Column(name = "entity_id")
    private Long entityId;

    /**
     * 关联的实体类型（如'comment', 'like', 'story'等）
     */
    @Column(name = "entity_type", length = 50)
    private String entityType;

    /**
     * 是否已读
     * 0: 未读
     * 1: 已读
     */
    @Column(name = "is_read", nullable = false)
    private Integer isRead;

    /**
     * 创建时间
     */
    @Column(name = "create_time", nullable = false, updatable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Column(name = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标志
     * 0: 未删除
     * 1: 已删除
     */
    @Column(name = "is_deleted", nullable = false)
    @TableLogic
    private Integer isDeleted;

    /**
     * 额外数据（JSON格式）
     */
    @Column(name = "extra_data", columnDefinition = "JSON")
    private String extraData;

    /**
     * 通知优先级
     * 0: 普通
     * 1: 重要
     * 2: 紧急
     */
    @Column(name = "priority")
    private Integer priority;

    /**
     * 发送者信息（冗余字段，方便前端显示）
     */
    @Column(name = "sender_info")
    private String senderInfo;

    /**
     * 关联的URL（点击通知跳转的链接）
     */
    @Column(name = "related_url", length = 500)
    private String relatedUrl;

    /**
     * 通知是否有效
     */
    @Column(name = "is_valid", nullable = false)
    private Integer isValid;
}