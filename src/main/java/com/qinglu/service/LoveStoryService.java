package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.LoveStory;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 爱情故事服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface LoveStoryService extends IService<LoveStory> {
    
    /**
     * 根据用户ID获取爱情故事列表
     * 
     * @param userId 用户ID
     * @return 爱情故事列表
     */
    List<LoveStory> getStoriesByUserId(Long userId);
    
    /**
     * 根据类型获取爱情故事列表
     * 
     * @param userId 用户ID
     * @param storyType 故事类型
     * @return 爱情故事列表
     */
    List<LoveStory> getStoriesByType(Long userId, Integer storyType);
    
    /**
     * 根据日期范围获取爱情故事列表
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 爱情故事列表
     */
    List<LoveStory> getStoriesByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * 根据标签获取爱情故事列表
     * 
     * @param userId 用户ID
     * @param tag 标签
     * @return 爱情故事列表
     */
    List<LoveStory> getStoriesByTag(Long userId, String tag);
    
    /**
     * 创建爱情故事
     * 
     * @param userId 用户ID
     * @param loveStory 爱情故事对象
     * @return 创建的爱情故事
     */
    LoveStory createStory(Long userId, LoveStory loveStory);
    
    /**
     * 更新爱情故事
     * 
     * @param userId 用户ID
     * @param storyId 故事ID
     * @param loveStory 爱情故事对象
     * @return 更新后的爱情故事
     */
    LoveStory updateStory(Long userId, Long storyId, LoveStory loveStory);
    
    /**
     * 删除爱情故事
     * 
     * @param userId 用户ID
     * @param storyId 故事ID
     * @return 是否删除成功
     */
    boolean deleteStory(Long userId, Long storyId);
    
    /**
     * 获取故事详情（同时增加浏览量）
     * 
     * @param storyId 故事ID
     * @return 爱情故事详情
     */
    LoveStory getStoryDetail(Long storyId);
    
    /**
     * 增加故事点赞数
     * 
     * @param storyId 故事ID
     * @return 更新后的点赞数
     */
    int incrementLikesCount(Long storyId);
    
    /**
     * 查询热门故事（按点赞数排序）
     * 
     * @param userId 用户ID
     * @param limit 限制数量
     * @return 热门故事列表
     */
    List<LoveStory> getHotStories(Long userId, Integer limit);
    
    /**
     * 搜索故事
     * 
     * @param userId 用户ID
     * @param keyword 搜索关键词
     * @return 匹配的故事列表
     */
    List<LoveStory> searchStories(Long userId, String keyword);
    
    /**
     * 获取公开故事
     * 
     * @param limit 限制数量
     * @param offset 偏移量
     * @return 公开故事列表
     */
    List<LoveStory> getPublicStories(Integer limit, Integer offset);
    
    /**
     * 切换故事公开状态
     * 
     * @param userId 用户ID
     * @param storyId 故事ID
     * @return 更新后的故事
     */
    LoveStory togglePublicStatus(Long userId, Long storyId);
}