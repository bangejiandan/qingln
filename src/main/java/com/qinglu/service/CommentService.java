package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Comment;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 评论服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface CommentService extends IService<Comment> {
    
    /**
     * 根据故事ID获取评论列表
     * 
     * @param storyId 爱情故事ID
     * @param parentId 父评论ID（0表示查询一级评论）
     * @return 评论列表
     */
    List<Comment> getCommentsByStoryId(Long storyId, Long parentId);
    
    /**
     * 根据用户ID获取评论列表
     * 
     * @param userId 用户ID
     * @return 用户的评论列表
     */
    List<Comment> getCommentsByUserId(Long userId);
    
    /**
     * 创建评论
     * 
     * @param userId 用户ID
     * @param comment 评论对象
     * @return 创建的评论
     */
    Comment createComment(Long userId, Comment comment);
    
    /**
     * 删除评论
     * 
     * @param userId 用户ID
     * @param commentId 评论ID
     * @return 是否删除成功
     */
    boolean deleteComment(Long userId, Long commentId);
    
    /**
     * 点赞评论
     * 
     * @param commentId 评论ID
     * @return 更新后的点赞数
     */
    int likeComment(Long commentId);
    
    /**
     * 取消点赞评论
     * 
     * @param commentId 评论ID
     * @return 更新后的点赞数
     */
    int unlikeComment(Long commentId);
    
    /**
     * 获取评论详情
     * 
     * @param commentId 评论ID
     * @return 评论详情
     */
    Comment getCommentDetail(Long commentId);
    
    /**
     * 根据状态获取评论
     * 
     * @param storyId 爱情故事ID
     * @param status 评论状态
     * @return 符合状态的评论列表
     */
    List<Comment> getCommentsByStatus(Long storyId, Integer status);
    
    /**
     * 获取热门评论（按点赞数排序）
     * 
     * @param storyId 爱情故事ID
     * @param parentId 父评论ID
     * @param limit 限制数量
     * @return 热门评论列表
     */
    List<Comment> getHotComments(Long storyId, Long parentId, Integer limit);
    
    /**
     * 根据日期范围获取评论
     * 
     * @param storyId 爱情故事ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 日期范围内的评论列表
     */
    List<Comment> getCommentsByDateRange(Long storyId, LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * 置顶评论
     * 
     * @param userId 用户ID
     * @param commentId 评论ID
     * @return 更新后的评论
     */
    Comment topComment(Long userId, Long commentId);
    
    /**
     * 取消置顶评论
     * 
     * @param userId 用户ID
     * @param commentId 评论ID
     * @return 更新后的评论
     */
    Comment untopComment(Long userId, Long commentId);
    
    /**
     * 获取评论的回复列表
     * 
     * @param commentId 评论ID
     * @return 回复列表
     */
    List<Comment> getReplies(Long commentId);
}