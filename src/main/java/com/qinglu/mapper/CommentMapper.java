package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qinglu.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 评论数据访问接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
public interface CommentMapper extends BaseMapper<Comment> {
    
    /**
     * 根据故事ID查询评论列表
     * 
     * @param storyId 爱情故事ID
     * @param parentId 父评论ID（0表示查询一级评论）
     * @return 评论列表
     */
    List<Comment> selectByStoryId(@Param("storyId") Long storyId, @Param("parentId") Long parentId);
    
    /**
     * 根据用户ID查询评论列表
     * 
     * @param userId 用户ID
     * @return 评论列表
     */
    List<Comment> selectByUserId(@Param("userId") Long userId);
    
    /**
     * 根据状态查询评论列表
     * 
     * @param storyId 爱情故事ID
     * @param status 评论状态
     * @return 评论列表
     */
    List<Comment> selectByStatus(@Param("storyId") Long storyId, @Param("status") Integer status);
    
    /**
     * 根据日期范围查询评论
     * 
     * @param storyId 爱情故事ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 评论列表
     */
    List<Comment> selectByDateRange(@Param("storyId") Long storyId, 
                                   @Param("startDate") LocalDateTime startDate, 
                                   @Param("endDate") LocalDateTime endDate);
    
    /**
     * 查询置顶评论
     * 
     * @param storyId 爱情故事ID
     * @return 置顶评论列表
     */
    List<Comment> selectTopComments(@Param("storyId") Long storyId);
    
    /**
     * 增加点赞数
     * 
     * @param id 评论ID
     * @param count 增加数量
     * @return 更新结果
     */
    int incrementLikesCount(@Param("id") Long id, @Param("count") Integer count);
    
    /**
     * 增加回复数
     * 
     * @param id 评论ID
     * @param count 增加数量
     * @return 更新结果
     */
    int incrementRepliesCount(@Param("id") Long id, @Param("count") Integer count);
    
    /**
     * 按点赞数排序查询评论
     * 
     * @param storyId 爱情故事ID
     * @param parentId 父评论ID
     * @param limit 限制数量
     * @return 评论列表
     */
    List<Comment> selectOrderByLikes(@Param("storyId") Long storyId, 
                                    @Param("parentId") Long parentId, 
                                    @Param("limit") Integer limit);
    
    /**
     * 查询回复列表
     * 
     * @param parentId 父评论ID
     * @return 回复列表
     */
    List<Comment> selectReplies(@Param("parentId") Long parentId);
}