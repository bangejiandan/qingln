package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Notification;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 通知服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface NotificationService extends IService<Notification> {

    /**
     * 根据用户ID获取通知列表
     * 
     * @param userId 用户ID
     * @param limit 每页数量
     * @param page 页码
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserId(Long userId, Integer limit, Integer page);

    /**
     * 根据用户ID和已读状态获取通知列表
     * 
     * @param userId 用户ID
     * @param isRead 是否已读（0: 未读，1: 已读）
     * @param limit 每页数量
     * @param page 页码
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserIdAndIsRead(Long userId, Integer isRead, Integer limit, Integer page);

    /**
     * 根据用户ID和通知类型获取通知列表
     * 
     * @param userId 用户ID
     * @param type 通知类型
     * @param limit 每页数量
     * @param page 页码
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserIdAndType(Long userId, Integer type, Integer limit, Integer page);

    /**
     * 标记单个通知为已读
     * 
     * @param userId 用户ID
     * @param notificationId 通知ID
     * @return 是否标记成功
     */
    boolean markAsRead(Long userId, Long notificationId);

    /**
     * 标记所有通知为已读
     * 
     * @param userId 用户ID
     * @return 标记的通知数量
     */
    int markAllAsRead(Long userId);

    /**
     * 获取用户未读通知数量
     * 
     * @param userId 用户ID
     * @return 未读通知数量
     */
    int getUnreadCount(Long userId);

    /**
     * 删除单个通知
     * 
     * @param userId 用户ID
     * @param notificationId 通知ID
     * @return 是否删除成功
     */
    boolean deleteNotification(Long userId, Long notificationId);

    /**
     * 批量删除通知
     * 
     * @param userId 用户ID
     * @param notificationIds 通知ID列表
     * @return 删除的通知数量
     */
    int batchDeleteNotifications(Long userId, List<Long> notificationIds);

    /**
     * 创建通知
     * 
     * @param notification 通知对象
     * @return 创建的通知对象
     */
    Notification createNotification(Notification notification);

    /**
     * 根据用户ID和日期范围获取通知
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param limit 每页数量
     * @param page 页码
     * @return 通知列表
     */
    List<Notification> getNotificationsByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate, Integer limit, Integer page);

    /**
     * 根据用户ID和优先级获取通知
     * 
     * @param userId 用户ID
     * @param priority 优先级
     * @param limit 每页数量
     * @param page 页码
     * @return 通知列表
     */
    List<Notification> getNotificationsByPriority(Long userId, Integer priority, Integer limit, Integer page);

    /**
     * 获取用户最近的通知
     * 
     * @param userId 用户ID
     * @param count 获取数量
     * @return 通知列表
     */
    List<Notification> getRecentNotifications(Long userId, Integer count);
}