package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Message;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 留言服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface MessageService extends IService<Message> {

    /**
     * 根据发送者ID获取留言列表
     * 
     * @param senderId 发送者ID
     * @return 留言列表
     */
    List<Message> getMessagesBySenderId(Long senderId);

    /**
     * 根据接收者ID获取留言列表
     * 
     * @param receiverId 接收者ID
     * @return 留言列表
     */
    List<Message> getMessagesByReceiverId(Long receiverId);

    /**
     * 创建新留言
     * 
     * @param senderId 发送者ID
     * @param message 留言信息
     * @return 创建的留言
     */
    Message createMessage(Long senderId, Message message);

    /**
     * 更新留言
     * 
     * @param messageId 留言ID
     * @param message 留言信息
     * @return 更新后的留言
     */
    Message updateMessage(Long messageId, Message message);

    /**
     * 删除留言
     * 
     * @param messageId 留言ID
     * @return 是否删除成功
     */
    boolean deleteMessage(Long messageId);

    /**
     * 获取公开留言列表
     * 
     * @return 公开留言列表
     */
    List<Message> getPublicMessages();

    /**
     * 根据日期范围获取留言
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 留言列表
     */
    List<Message> getMessagesByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 点赞留言
     * 
     * @param messageId 留言ID
     * @return 点赞后的留言
     */
    Message likeMessage(Long messageId);

    /**
     * 取消点赞留言
     * 
     * @param messageId 留言ID
     * @return 取消点赞后的留言
     */
    Message unlikeMessage(Long messageId);
}