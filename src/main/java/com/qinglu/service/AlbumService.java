package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Album;

import java.util.List;

/**
 * 相册服务接口
 * 提供相册相关的业务功能
 */
public interface AlbumService extends IService<Album> {

    /**
     * 创建新相册
     * @param userId 用户ID
     * @param album 相册信息
     * @return 创建成功的相册
     */
    Album createAlbum(Long userId, Album album);

    /**
     * 根据用户ID获取相册列表
     * @param userId 用户ID
     * @return 相册列表
     */
    List<Album> getAlbumsByUserId(Long userId);

    /**
     * 获取相册详情
     * @param albumId 相册ID
     * @return 相册详情
     */
    Album getAlbumDetail(Long albumId);

    /**
     * 更新相册信息
     * @param albumId 相册ID
     * @param album 相册新信息
     * @return 更新后的相册
     */
    Album updateAlbum(Long albumId, Album album);

    /**
     * 删除相册
     * @param albumId 相册ID
     * @return 是否删除成功
     */
    boolean deleteAlbum(Long albumId);

    /**
     * 获取用户相册数量
     * @param userId 用户ID
     * @return 相册数量
     */
    Integer getAlbumCountByUserId(Long userId);

    /**
     * 增加相册照片数量
     * @param albumId 相册ID
     */
    void incrementPhotoCount(Long albumId);

    /**
     * 减少相册照片数量
     * @param albumId 相册ID
     */
    void decrementPhotoCount(Long albumId);

    /**
     * 检查相册是否存在
     * @param albumId 相册ID
     * @return 是否存在
     */
    boolean existsAlbum(Long albumId);

    /**
     * 切换相册公开状态
     * @param albumId 相册ID
     * @return 切换后的相册
     */
    Album togglePublicStatus(Long albumId);
}