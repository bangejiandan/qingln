package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 相册实体类
 * 用于存储情侣照片相册信息
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("album")
public class Album {

    private static final long serialVersionUID = 1L;

    /**
     * 相册ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 相册名称
     */
    private String name;

    /**
     * 相册描述
     */
    private String description;

    /**
     * 封面照片ID
     */
    private Long coverPhotoId;

    /**
     * 照片数量
     */
    private Integer photoCount;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 是否公开
     */
    private Boolean isPublic;

    /**
     * 备注信息
     */
    private String remark;
    private String createdAt;
    private String updatedAt;
    private String status;

}