package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qinglu.entity.Photo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 照片Mapper接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
public interface PhotoMapper extends BaseMapper<Photo> {

    /**
     * 分页查询用户的照片
     * 
     * @param page 分页参数
     * @param userId 用户ID
     * @param category 照片分类 (可选)
     * @param status 照片状态 (可选)
     * @return 分页结果
     */
    IPage<Photo> selectByUserIdWithPage(Page<Photo> page,
                                      @Param("userId") Long userId,
                                      @Param("category") Integer category,
                                      @Param("status") Integer status);

    /**
     * 查询用户的照片统计
     * 
     * @param userId 用户ID
     * @return 照片统计信息
     */
    Integer selectPhotoCountByUserId(@Param("userId") Long userId);

    /**
     * 查询热门照片 (按点赞数排序)
     * 
     * @param limit 限制数量
     * @return 照片列表
     */
    List<Photo> selectPopularPhotos(@Param("limit") Integer limit);

    /**
     * 查询最新照片
     * 
     * @param userId 用户ID
     * @param limit 限制数量
     * @return 照片列表
     */
    List<Photo> selectLatestPhotos(@Param("userId") Long userId, @Param("limit") Integer limit);

    /**
     * 按分类统计照片数量
     * 
     * @param userId 用户ID
     * @return 分类统计结果
     */
    List<Object> selectCategoryStatistics(@Param("userId") Long userId);

    /**
     * 更新照片点赞数
     * 
     * @param photoId 照片ID
     * @param increment 增量 (可为负数)
     * @return 影响行数
     */
    int updateLikeCount(@Param("photoId") Long photoId, @Param("increment") Integer increment);

    /**
     * 更新照片浏览次数
     * 
     * @param photoId 照片ID
     * @param increment 增量
     * @return 影响行数
     */
    int updateViewCount(@Param("photoId") Long photoId, @Param("increment") Integer increment);
}