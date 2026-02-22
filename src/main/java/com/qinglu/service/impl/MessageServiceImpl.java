package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Message;
import com.qinglu.mapper.MessageMapper;
import com.qinglu.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 留言服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {

    private final MessageMapper messageMapper;

    @Override
    public List<Message> getMessagesBySenderId(Long senderId) {
        log.debug("获取发送者ID为{}的留言列表", senderId);
        // 使用条件查询，根据MessageMapper接口调整实现
        Page<Message> page = new Page<>(1, 1000); // 设置一个较大的页面大小
        return messageMapper.selectWithPage(page, null, senderId, null).getRecords();
    }

    @Override
    public List<Message> getMessagesByReceiverId(Long receiverId) {
        log.debug("获取接收者ID为{}的留言列表", receiverId);
        // 使用条件查询，根据MessageMapper接口调整实现
        Page<Message> page = new Page<>(1, 1000); // 设置一个较大的页面大小
        return messageMapper.selectWithPage(page, null, null, receiverId).getRecords();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Message createMessage(Long senderId, Message message) {
        log.debug("用户ID={}创建新留言", senderId);
        
        // 设置发送者ID
        message.setSenderId(senderId);
        
        // 初始化点赞数和回复数
        message.setLikeCount(0);
        message.setReplyCount(0);
        
        // 设置创建时间和更新时间会被自动填充
        
        // 保存留言
        messageMapper.insert(message);
        
        return message;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Message updateMessage(Long messageId, Message message) {
        log.debug("更新留言ID={}", messageId);
        
        // 检查留言是否存在
        Message existingMessage = messageMapper.selectById(messageId);
        if (existingMessage == null) {
            throw new RuntimeException("留言不存在");
        }
        
        // 更新留言信息，保留原有ID、发送者ID、点赞数和回复数
        message.setId(messageId);
        message.setSenderId(existingMessage.getSenderId());
        message.setLikeCount(existingMessage.getLikeCount());
        message.setReplyCount(existingMessage.getReplyCount());
        message.setCreatedAt(existingMessage.getCreatedAt());
        // 更新时间会被自动填充
        
        messageMapper.updateById(message);
        
        return messageMapper.selectById(messageId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteMessage(Long messageId) {
        log.debug("删除留言ID={}", messageId);
        
        // 检查留言是否存在
        Message message = messageMapper.selectById(messageId);
        if (message == null) {
            throw new RuntimeException("留言不存在");
        }
        
        // 删除留言
        return messageMapper.deleteById(messageId) > 0;
    }

    @Override
    public List<Message> getPublicMessages() {
        log.debug("获取所有公开留言");
        // 类型为1表示公开留言
        Page<Message> page = new Page<>(1, 1000); // 设置一个较大的页面大小
        return messageMapper.selectWithPage(page, 1, null, null).getRecords();
    }

    @Override
    public List<Message> getMessagesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("获取日期范围[{}, {}]内的留言", startDate, endDate);
        // 由于MessageMapper没有直接的日期范围查询方法，我们需要使用BaseMapper的条件构造器
        return lambdaQuery()
                .between(Message::getCreatedAt, startDate, endDate)
                .list();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Message likeMessage(Long messageId) {
        log.debug("点赞留言ID={}", messageId);
        
        // 检查留言是否存在
        Message message = messageMapper.selectById(messageId);
        if (message == null) {
            throw new RuntimeException("留言不存在");
        }
        
        // 使用专门的updateLikeCount方法增加点赞数
        messageMapper.updateLikeCount(messageId, 1);
        
        // 更新更新时间
        message.setUpdatedAt(LocalDateTime.now());
        messageMapper.updateById(message);
        
        // 重新查询以获取最新数据
        return messageMapper.selectById(messageId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Message unlikeMessage(Long messageId) {
        log.debug("取消点赞留言ID={}", messageId);
        
        // 检查留言是否存在
        Message message = messageMapper.selectById(messageId);
        if (message == null) {
            throw new RuntimeException("留言不存在");
        }
        
        // 确保点赞数不小于0再减少
        if (message.getLikeCount() > 0) {
            messageMapper.updateLikeCount(messageId, -1);
        }
        
        // 更新更新时间
        message.setUpdatedAt(LocalDateTime.now());
        messageMapper.updateById(message);
        
        // 重新查询以获取最新数据
        return messageMapper.selectById(messageId);
    }
}