package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Comment;
import com.qinglu.mapper.CommentMapper;
import com.qinglu.mapper.LoveStoryMapper;
import com.qinglu.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 评论服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {
    
    @Autowired
    private CommentMapper commentMapper;
    
    @Autowired
    private LoveStoryMapper loveStoryMapper;
    
    @Override
    public List<Comment> getCommentsByStoryId(Long storyId, Long parentId) {
        return commentMapper.selectByStoryId(storyId, parentId);
    }
    
    @Override
    public List<Comment> getCommentsByUserId(Long userId) {
        return commentMapper.selectByUserId(userId);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Comment createComment(Long userId, Comment comment) {
        // 设置基本属性
        comment.setUserId(userId);
        comment.setCreateTime(LocalDateTime.now());
        comment.setUpdateTime(LocalDateTime.now());
        comment.setLikesCount(0);
        comment.setRepliesCount(0);
        comment.setIsDeleted(0);
        comment.setStatus(0); // 默认正常状态
        
        // 保存评论
        this.save(comment);
        
        // 增加故事评论数
        if (comment.getStoryId() != null) {
            loveStoryMapper.incrementCommentsCount(comment.getStoryId(), 1);
        }
        
        // 如果是回复评论，增加父评论的回复数
        if (comment.getParentId() != null && comment.getParentId() > 0) {
            commentMapper.incrementRepliesCount(comment.getParentId(), 1);
        }
        
        return comment;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteComment(Long userId, Long commentId) {
        // 验证评论是否存在
        Comment existingComment = this.getById(commentId);
        if (existingComment == null) {
            throw new RuntimeException("评论不存在");
        }
        
        // 验证权限
        if (!existingComment.getUserId().equals(userId)) {
            throw new RuntimeException("无权限删除该评论");
        }
        
        // 执行删除
        boolean result = this.removeById(commentId);
        
        // 如果删除成功，减少故事评论数
        if (result && existingComment.getStoryId() != null) {
            loveStoryMapper.incrementCommentsCount(existingComment.getStoryId(), -1);
        }
        
        // 如果是回复评论，减少父评论的回复数
        if (result && existingComment.getParentId() != null && existingComment.getParentId() > 0) {
            commentMapper.incrementRepliesCount(existingComment.getParentId(), -1);
        }
        
        return result;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int likeComment(Long commentId) {
        // 验证评论是否存在
        Comment comment = this.getById(commentId);
        if (comment == null) {
            throw new RuntimeException("评论不存在");
        }
        
        // 增加点赞数
        commentMapper.incrementLikesCount(commentId, 1);
        
        // 返回最新点赞数
        return Optional.ofNullable(this.getById(commentId).getLikesCount()).orElse(0);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int unlikeComment(Long commentId) {
        // 验证评论是否存在
        Comment comment = this.getById(commentId);
        if (comment == null) {
            throw new RuntimeException("评论不存在");
        }
        
        // 减少点赞数，但不允许为负数
        int currentLikes = Optional.ofNullable(comment.getLikesCount()).orElse(0);
        if (currentLikes > 0) {
            commentMapper.incrementLikesCount(commentId, -1);
        }
        
        // 返回最新点赞数
        return Math.max(0, Optional.ofNullable(this.getById(commentId).getLikesCount()).orElse(0));
    }
    
    @Override
    public Comment getCommentDetail(Long commentId) {
        // 验证评论是否存在
        Comment comment = this.getById(commentId);
        if (comment == null) {
            throw new RuntimeException("评论不存在");
        }
        
        return comment;
    }
    
    @Override
    public List<Comment> getCommentsByStatus(Long storyId, Integer status) {
        return commentMapper.selectByStatus(storyId, status);
    }
    
    @Override
    public List<Comment> getHotComments(Long storyId, Long parentId, Integer limit) {
        return commentMapper.selectOrderByLikes(storyId, parentId, limit);
    }
    
    @Override
    public List<Comment> getCommentsByDateRange(Long storyId, LocalDateTime startDate, LocalDateTime endDate) {
        return commentMapper.selectByDateRange(storyId, startDate, endDate);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Comment topComment(Long userId, Long commentId) {
        // 验证评论是否存在
        Comment comment = this.getById(commentId);
        if (comment == null) {
            throw new RuntimeException("评论不存在");
        }
        
        // 验证权限 (只有故事作者才能置顶评论)
        // 这里简化处理，实际应该查询故事作者并验证
        
        // 置顶评论
        comment.setIsTop(true);
        comment.setUpdateTime(LocalDateTime.now());
        
        // 保存更新
        this.updateById(comment);
        return comment;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Comment untopComment(Long userId, Long commentId) {
        // 验证评论是否存在
        Comment comment = this.getById(commentId);
        if (comment == null) {
            throw new RuntimeException("评论不存在");
        }
        
        // 验证权限 (只有故事作者才能取消置顶)
        // 这里简化处理，实际应该查询故事作者并验证
        
        // 取消置顶评论
        comment.setIsTop(false);
        comment.setUpdateTime(LocalDateTime.now());
        
        // 保存更新
        this.updateById(comment);
        return comment;
    }
    
    @Override
    public List<Comment> getReplies(Long commentId) {
        return commentMapper.selectReplies(commentId);
    }
}