package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qinglu.entity.Album;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 相册Mapper接口
 * 用于相册相关的数据访问操作
 */
@Mapper
public interface AlbumMapper extends BaseMapper<Album> {

    /**
     * 根据用户ID查询相册列表
     * @param userId 用户ID
     * @return 相册列表
     */
    List<Album> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据用户ID统计相册数量
     * @param userId 用户ID
     * @return 相册数量
     */
    Integer countByUserId(@Param("userId") Long userId);

    /**
     * 增加相册照片数量
     * @param albumId 相册ID
     */
    @Update("UPDATE album SET photo_count = photo_count + 1 WHERE id = #{albumId}")
    void incrementPhotoCount(@Param("albumId") Long albumId);

    /**
     * 减少相册照片数量
     * @param albumId 相册ID
     */
    @Update("UPDATE album SET photo_count = photo_count - 1 WHERE id = #{albumId} AND photo_count > 0")
    void decrementPhotoCount(@Param("albumId") Long albumId);

    /**
     * 批量更新相册封面
     * @param photoId 照片ID
     * @param albumId 相册ID
     */
    @Update("UPDATE album SET cover_photo_id = #{photoId} WHERE id = #{albumId}")
    void updateCoverPhoto(@Param("photoId") Long photoId, @Param("albumId") Long albumId);
}