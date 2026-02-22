package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.LoveStory;
import com.qinglu.mapper.LoveStoryMapper;
import com.qinglu.service.LoveStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 爱情故事服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Service
public class LoveStoryServiceImpl extends ServiceImpl<LoveStoryMapper, LoveStory> implements LoveStoryService {
    
    @Autowired
    private LoveStoryMapper loveStoryMapper;
    
    @Override
    public List<LoveStory> getStoriesByUserId(Long userId) {
        return loveStoryMapper.selectByUserId(userId);
    }
    
    @Override
    public List<LoveStory> getStoriesByType(Long userId, Integer storyType) {
        return loveStoryMapper.selectByType(userId, storyType);
    }
    
    @Override
    public List<LoveStory> getStoriesByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        return loveStoryMapper.selectByDateRange(userId, startDate, endDate);
    }
    
    @Override
    public List<LoveStory> getStoriesByTag(Long userId, String tag) {
        return loveStoryMapper.selectByTag(userId, tag);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoveStory createStory(Long userId, LoveStory loveStory) {
        // 设置基本属性
        loveStory.setUserId(userId);
        loveStory.setCreateTime(LocalDateTime.now());
        loveStory.setUpdateTime(LocalDateTime.now());
        loveStory.setLikesCount(0);
        loveStory.setCommentsCount(0);
        loveStory.setViewsCount(0);
        loveStory.setIsDeleted(0);
        
        // 保存故事
        this.save(loveStory);
        return loveStory;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoveStory updateStory(Long userId, Long storyId, LoveStory loveStory) {
        // 验证故事是否存在
        LoveStory existingStory = this.getById(storyId);
        if (existingStory == null) {
            throw new RuntimeException("爱情故事不存在");
        }
        
        // 验证权限
        if (!existingStory.getUserId().equals(userId)) {
            throw new RuntimeException("无权限修改该爱情故事");
        }
        
        // 更新属性
        loveStory.setId(storyId);
        loveStory.setUserId(userId);
        loveStory.setUpdateTime(LocalDateTime.now());
        
        // 保存更新
        this.updateById(loveStory);
        return this.getById(storyId);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteStory(Long userId, Long storyId) {
        // 验证故事是否存在
        LoveStory existingStory = this.getById(storyId);
        if (existingStory == null) {
            throw new RuntimeException("爱情故事不存在");
        }
        
        // 验证权限
        if (!existingStory.getUserId().equals(userId)) {
            throw new RuntimeException("无权限删除该爱情故事");
        }
        
        // 执行删除
        return this.removeById(storyId);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoveStory getStoryDetail(Long storyId) {
        // 验证故事是否存在
        LoveStory loveStory = this.getById(storyId);
        if (loveStory == null) {
            throw new RuntimeException("爱情故事不存在");
        }
        
        // 增加浏览量
        loveStoryMapper.incrementViewsCount(storyId);
        
        // 重新获取最新数据
        return this.getById(storyId);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int incrementLikesCount(Long storyId) {
        // 验证故事是否存在
        LoveStory loveStory = this.getById(storyId);
        if (loveStory == null) {
            throw new RuntimeException("爱情故事不存在");
        }
        
        // 增加点赞数
        loveStoryMapper.incrementLikesCount(storyId, 1);
        
        // 返回最新点赞数
        return Optional.ofNullable(this.getById(storyId).getLikesCount()).orElse(0);
    }
    
    @Override
    public List<LoveStory> getHotStories(Long userId, Integer limit) {
        return loveStoryMapper.selectOrderByLikes(userId, limit);
    }
    
    @Override
    public List<LoveStory> searchStories(Long userId, String keyword) {
        return loveStoryMapper.searchStories(userId, keyword);
    }
    
    @Override
    public List<LoveStory> getPublicStories(Integer limit, Integer offset) {
        return loveStoryMapper.selectPublicStories(limit, offset);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoveStory togglePublicStatus(Long userId, Long storyId) {
        // 验证故事是否存在
        LoveStory loveStory = this.getById(storyId);
        if (loveStory == null) {
            throw new RuntimeException("爱情故事不存在");
        }
        
        // 验证权限
        if (!loveStory.getUserId().equals(userId)) {
            throw new RuntimeException("无权限修改该爱情故事的公开状态");
        }
        
        // 切换公开状态
        loveStory.setIsPublic(!Boolean.TRUE.equals(loveStory.getIsPublic()));
        loveStory.setUpdateTime(LocalDateTime.now());
        
        // 保存更新
        this.updateById(loveStory);
        return loveStory;
    }
}