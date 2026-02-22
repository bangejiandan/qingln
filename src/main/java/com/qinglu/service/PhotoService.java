package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Photo;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 照片服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface PhotoService extends IService<Photo> {

    /**
     * 根据用户ID获取照片列表
     * 
     * @param userId 用户ID
     * @return 照片列表
     */
    List<Photo> getPhotosByUserId(Long userId);

    /**
     * 上传照片
     * 
     * @param userId 用户ID
     * @param file 照片文件
     * @param photoInfo 照片信息
     * @return 上传的照片
     */
    Photo uploadPhoto(Long userId, MultipartFile file, Photo photoInfo);

    /**
     * 更新照片信息
     * 
     * @param photoId 照片ID
     * @param photoInfo 照片信息
     * @return 更新后的照片
     */
    Photo updatePhoto(Long photoId, Photo photoInfo);

    /**
     * 删除照片
     * 
     * @param photoId 照片ID
     * @return 是否删除成功
     */
    boolean deletePhoto(Long photoId);

    /**
     * 设置照片为封面
     * 
     * @param photoId 照片ID
     * @return 是否设置成功
     */
    boolean setCoverPhoto(Long photoId);

    /**
     * 根据相册ID获取照片
     * 
     * @param albumId 相册ID
     * @return 照片列表
     */
    List<Photo> getPhotosByAlbumId(Long albumId);

    /**
     * 根据日期范围获取照片
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 照片列表
     */
    List<Photo> getPhotosByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 获取最近上传的照片
     * 
     * @param userId 用户ID
     * @param limit 限制数量
     * @return 照片列表
     */
    List<Photo> getRecentPhotos(Long userId, Integer limit);
}