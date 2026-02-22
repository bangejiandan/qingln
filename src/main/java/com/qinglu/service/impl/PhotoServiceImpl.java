package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Photo;
import com.qinglu.mapper.PhotoMapper;
import com.qinglu.service.PhotoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * 照片服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PhotoServiceImpl extends ServiceImpl<PhotoMapper, Photo> implements PhotoService {

    private final PhotoMapper photoMapper;

    @Override
    public List<Photo> getPhotosByUserId(Long userId) {
        log.debug("获取用户ID为{}的照片列表", userId);
        // 使用分页查询，但设置一个较大的页面大小
        Page<Photo> page = new Page<>(1, 1000);
        return photoMapper.selectByUserIdWithPage(page, userId, null, null).getRecords();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Photo uploadPhoto(Long userId, MultipartFile file, Photo photoInfo) {
        log.debug("用户ID={}上传照片", userId);
        
        // 检查文件是否为空
        if (file.isEmpty()) {
            throw new RuntimeException("上传的文件不能为空");
        }
        
        try {
            // 这里简化处理，实际应该有文件存储逻辑
            // 生成随机文件名
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            
            // 实际项目中应该有文件存储服务，这里仅做模拟
            // 例如：fileStorageService.storeFile(file, fileName);
            
            // 设置照片基本信息
            photoInfo.setUserId(userId);
            photoInfo.setImageUrl("/uploads/photos/" + fileName); // 模拟的URL
            photoInfo.setThumbnailUrl("/uploads/photos/thumbnails/" + fileName); // 模拟的缩略图URL
            
            // 设置文件信息
            photoInfo.setFileSize(file.getSize());
            photoInfo.setFileFormat(file.getContentType());
            
            // 初始化点赞数和浏览次数
            photoInfo.setLikeCount(0);
            photoInfo.setViewCount(0);
            
            // 设置拍摄日期（如果未提供）
            if (photoInfo.getTakenAt() == null) {
                photoInfo.setTakenAt(LocalDateTime.now());
            }
            
            // 保存照片信息
            photoMapper.insert(photoInfo);
            
            return photoInfo;
        } catch (Exception e) {
            log.error("上传照片失败", e);
            throw new RuntimeException("上传照片失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Photo updatePhoto(Long photoId, Photo photoInfo) {
        log.debug("更新照片ID={}", photoId);
        
        // 检查照片是否存在
        Photo existingPhoto = photoMapper.selectById(photoId);
        if (existingPhoto == null) {
            throw new RuntimeException("照片不存在");
        }
        
        // 更新照片信息
        photoInfo.setId(photoId);
        photoInfo.setUserId(existingPhoto.getUserId());
        photoInfo.setImageUrl(existingPhoto.getImageUrl());
        photoInfo.setThumbnailUrl(existingPhoto.getThumbnailUrl());
        photoInfo.setFileSize(existingPhoto.getFileSize());
        photoInfo.setFileFormat(existingPhoto.getFileFormat());
        photoInfo.setLikeCount(existingPhoto.getLikeCount());
        photoInfo.setViewCount(existingPhoto.getViewCount());
        photoInfo.setCreatedAt(existingPhoto.getCreatedAt());
        // 更新时间会被自动填充
        
        photoMapper.updateById(photoInfo);
        
        return photoMapper.selectById(photoId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePhoto(Long photoId) {
        log.debug("删除照片ID={}", photoId);
        
        // 检查照片是否存在
        Photo photo = photoMapper.selectById(photoId);
        if (photo == null) {
            throw new RuntimeException("照片不存在");
        }
        
        // 删除照片
        return photoMapper.deleteById(photoId) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean setCoverPhoto(Long photoId) {
        log.debug("设置照片ID={}为封面", photoId);
        
        // 检查照片是否存在
        Photo photo = photoMapper.selectById(photoId);
        if (photo == null) {
            throw new RuntimeException("照片不存在");
        }
        
        // 在实际项目中，这里应该有封面设置的逻辑
        // 例如：更新用户的封面照片ID
        
        return true;
    }

    @Override
    public List<Photo> getPhotosByAlbumId(Long albumId) {
        log.debug("获取相册ID为{}的照片列表", albumId);
        // 由于PhotoMapper没有直接的相册ID查询方法，我们需要使用BaseMapper的条件构造器
        // 注意：这里假设Photo实体类中有albumId字段，但实际上没有，需要根据实际情况调整
        // 实际项目中应该有相册和照片的关联表或字段
        return lambdaQuery().eq(Photo::getCategory, albumId).list();
    }

    @Override
    public List<Photo> getPhotosByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("获取用户ID={}在日期范围[{}, {}]内的照片", userId, startDate, endDate);
        // 使用BaseMapper的条件构造器
        return lambdaQuery()
                .eq(Photo::getUserId, userId)
                .between(Photo::getCreatedAt, startDate, endDate)
                .list();
    }

    @Override
    public List<Photo> getRecentPhotos(Long userId, Integer limit) {
        log.debug("获取用户ID={}最近上传的{}张照片", userId, limit);
        // 使用PhotoMapper的selectLatestPhotos方法
        return photoMapper.selectLatestPhotos(userId, limit);
    }
}