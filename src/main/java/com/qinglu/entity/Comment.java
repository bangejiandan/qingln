package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 评论实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Entity
@Table(name = "comment")
@Schema(description = "评论实体类")
public class Comment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @TableId(type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Long id;
    
    @Schema(description = "用户ID")
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    @Schema(description = "关联的爱情故事ID")
    @Column(name = "story_id", nullable = false)
    private Long storyId;
    
    @Schema(description = "父评论ID，用于回复功能，0表示一级评论")
    @Column(name = "parent_id")
    private Long parentId;
    
    @Schema(description = "评论内容")
    @Column(name = "content", nullable = false, columnDefinition = "text")
    private String content;
    
    @Schema(description = "点赞数")
    @Column(name = "likes_count")
    private Integer likesCount;
    
    @Schema(description = "回复数")
    @Column(name = "replies_count")
    private Integer repliesCount;
    
    @Schema(description = "是否置顶")
    @Column(name = "is_top")
    private Boolean isTop;
    
    @Schema(description = "是否匿名评论")
    @Column(name = "is_anonymous")
    private Boolean isAnonymous;
    
    @Schema(description = "评论状态：0-正常，1-待审核，2-已禁用")
    @Column(name = "status")
    private Integer status;
    
    @Schema(description = "被回复用户ID")
    @Column(name = "reply_to_user_id")
    private Long replyToUserId;
    
    @Schema(description = "被回复用户昵称")
    @Column(name = "reply_to_user_name")
    private String replyToUserName;
    
    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "create_time", nullable = false)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "update_time")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    @Schema(description = "是否删除：0-未删除，1-已删除")
    @Column(name = "is_deleted")
    @TableLogic
    private Integer isDeleted;
    private String createdAt;


}