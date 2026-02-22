package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 爱情故事实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Entity
@Table(name = "love_story")
@Schema(description = "爱情故事实体类")
public class LoveStory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @TableId(type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Long id;
    
    @Schema(description = "用户ID")
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    @Schema(description = "故事标题")
    @Column(name = "title", nullable = false)
    private String title;
    
    @Schema(description = "故事内容")
    @Column(name = "content", nullable = false, columnDefinition = "text")
    private String content;
    
    @Schema(description = "封面图片URL")
    @Column(name = "cover_image_url")
    private String coverImageUrl;
    
    @Schema(description = "其他图片URL列表，以逗号分隔")
    @Column(name = "image_urls", columnDefinition = "text")
    private String imageUrls;
    
    @Schema(description = "故事类型：0-普通故事，1-纪念日故事，2-特殊事件")
    @Column(name = "story_type")
    private Integer storyType;
    
    @Schema(description = "关联的纪念日ID")
    @Column(name = "anniversary_id")
    private Long anniversaryId;
    
    @Schema(description = "是否公开：0-私有，1-公开")
    @Column(name = "is_public")
    private Boolean isPublic;
    
    @Schema(description = "点赞数")
    @Column(name = "likes_count")
    private Integer likesCount;
    
    @Schema(description = "评论数")
    @Column(name = "comments_count")
    private Integer commentsCount;
    
    @Schema(description = "浏览量")
    @Column(name = "views_count")
    private Integer viewsCount;
    
    @Schema(description = "标签，以逗号分隔")
    @Column(name = "tags")
    private String tags;
    
    @Schema(description = "故事时间线")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "story_date")
    private LocalDateTime storyDate;
    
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
}