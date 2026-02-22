package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 照片实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "photos")
@TableName("photos")
public class Photo {

    /**
     * 照片ID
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
     * 照片标题
     */
    @Column(length = 100)
    private String title;

    /**
     * 照片描述
     */
    @Column(length = 500)
    private String description;

    /**
     * 照片URL
     */
    @NotBlank(message = "照片URL不能为空")
    @Column(name = "image_url", nullable = false, length = 500)
    private String imageUrl;

    /**
     * 缩略图URL
     */
    @Column(name = "thumbnail_url", length = 500)
    private String thumbnailUrl;

    /**
     * 照片分类 (1: 生活, 2: 旅行, 3: 节日, 4: 纪念日, 5: 其他)
     */
    @Column(columnDefinition = "TINYINT DEFAULT 5")
    private Integer category;

    /**
     * 照片标签 (JSON格式存储)
     */
    @Column(length = 200)
    private String tags;

    /**
     * 拍摄日期
     */
    @Column(name = "taken_at")
    private LocalDateTime takenAt;

    /**
     * 文件大小 (字节)
     */
    @Column(name = "file_size")
    private Long fileSize;

    /**
     * 文件格式
     */
    @Column(name = "file_format", length = 10)
    private String fileFormat;

    /**
     * 图片宽度
     */
    private Integer width;

    /**
     * 图片高度
     */
    private Integer height;

    /**
     * 点赞数
     */
    @Column(name = "like_count", columnDefinition = "INT DEFAULT 0")
    private Integer likeCount;

    /**
     * 浏览次数
     */
    @Column(name = "view_count", columnDefinition = "INT DEFAULT 0")
    private Integer viewCount;

    /**
     * 照片状态 (0: 正常, 1: 隐藏, 2: 私密)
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
    private String url;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}