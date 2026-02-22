package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qinglu.entity.LoveStory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 爱情故事数据访问接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
public interface LoveStoryMapper extends BaseMapper<LoveStory> {
    
    /**
     * 根据用户ID查询爱情故事列表
     * 
     * @param userId 用户ID
     * @return 爱情故事列表
     */
    List<LoveStory> selectByUserId(@Param("userId") Long userId);
    
    /**
     * 根据类型查询爱情故事列表
     * 
     * @param userId 用户ID
     * @param storyType 故事类型
     * @return 爱情故事列表
     */
    List<LoveStory> selectByType(@Param("userId") Long userId, @Param("storyType") Integer storyType);
    
    /**
     * 根据日期范围查询爱情故事列表
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 爱情故事列表
     */
    List<LoveStory> selectByDateRange(@Param("userId") Long userId, 
                                     @Param("startDate") LocalDateTime startDate, 
                                     @Param("endDate") LocalDateTime endDate);
    
    /**
     * 根据标签查询爱情故事列表
     * 
     * @param userId 用户ID
     * @param tag 标签
     * @return 爱情故事列表
     */
    List<LoveStory> selectByTag(@Param("userId") Long userId, @Param("tag") String tag);
    
    /**
     * 查询公开的爱情故事列表
     * 
     * @param limit 限制数量
     * @param offset 偏移量
     * @return 爱情故事列表
     */
    List<LoveStory> selectPublicStories(@Param("limit") Integer limit, @Param("offset") Integer offset);
    
    /**
     * 增加浏览量
     * 
     * @param id 爱情故事ID
     * @return 更新结果
     */
    int incrementViewsCount(@Param("id") Long id);
    
    /**
     * 增加点赞数
     * 
     * @param id 爱情故事ID
     * @param count 增加数量
     * @return 更新结果
     */
    int incrementLikesCount(@Param("id") Long id, @Param("count") Integer count);
    
    /**
     * 增加评论数
     * 
     * @param id 爱情故事ID
     * @param count 增加数量
     * @return 更新结果
     */
    int incrementCommentsCount(@Param("id") Long id, @Param("count") Integer count);
    
    /**
     * 按点赞数排序查询爱情故事
     * 
     * @param userId 用户ID
     * @param limit 限制数量
     * @return 爱情故事列表
     */
    List<LoveStory> selectOrderByLikes(@Param("userId") Long userId, @Param("limit") Integer limit);
    
    /**
     * 搜索爱情故事（按标题和内容）
     * 
     * @param userId 用户ID
     * @param keyword 关键词
     * @return 爱情故事列表
     */
    List<LoveStory> searchStories(@Param("userId") Long userId, @Param("keyword") String keyword);
}