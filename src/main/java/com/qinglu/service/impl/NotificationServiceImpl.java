package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Notification;
import com.qinglu.mapper.NotificationMapper;
import com.qinglu.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 通知服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationServiceImpl extends ServiceImpl<NotificationMapper, Notification> implements NotificationService {

    private final NotificationMapper notificationMapper;

    @Override
    public List<Notification> getNotificationsByUserId(Long userId, Integer limit, Integer page) {
        if (userId == null || limit == null || page == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        if (page < 1) {
            page = 1;
        }
        int offset = (page - 1) * limit;
        log.info("获取用户ID: {} 的通知列表，页码: {}, 每页数量: {}", userId, page, limit);
        return notificationMapper.getNotificationsByUserId(userId, limit, offset);
    }

    @Override
    public List<Notification> getNotificationsByUserIdAndIsRead(Long userId, Integer isRead, Integer limit, Integer page) {
        if (userId == null || isRead == null || limit == null || page == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        if (page < 1) {
            page = 1;
        }
        int offset = (page - 1) * limit;
        log.info("获取用户ID: {} 的通知列表，已读状态: {}, 页码: {}, 每页数量: {}", userId, isRead, page, limit);
        return notificationMapper.getNotificationsByUserIdAndIsRead(userId, isRead, limit, offset);
    }

    @Override
    public List<Notification> getNotificationsByUserIdAndType(Long userId, Integer type, Integer limit, Integer page) {
        if (userId == null || type == null || limit == null || page == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        if (page < 1) {
            page = 1;
        }
        int offset = (page - 1) * limit;
        log.info("获取用户ID: {} 的通知列表，类型: {}, 页码: {}, 每页数量: {}", userId, type, page, limit);
        return notificationMapper.getNotificationsByUserIdAndType(userId, type, limit, offset);
    }

    @Override
    public boolean markAsRead(Long userId, Long notificationId) {
        if (userId == null || notificationId == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        log.info("标记用户ID: {} 的通知ID: {} 为已读", userId, notificationId);
        // 先检查通知是否存在且属于该用户
        Notification notification = getById(notificationId);
        if (notification == null) {
            throw new RuntimeException("通知不存在");
        }
        if (!notification.getUserId().equals(userId)) {
            throw new RuntimeException("无权限操作该通知");
        }
        // 更新为已读
        notification.setIsRead(1);
        notification.setUpdateTime(LocalDateTime.now());
        return updateById(notification);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int markAllAsRead(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        log.info("标记用户ID: {} 的所有通知为已读", userId);
        return notificationMapper.markAllAsReadByUserId(userId);
    }

    @Override
    public int getUnreadCount(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        log.info("获取用户ID: {} 的未读通知数量", userId);
        return notificationMapper.countUnreadByUserId(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteNotification(Long userId, Long notificationId) {
        if (userId == null || notificationId == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        log.info("删除用户ID: {} 的通知ID: {}", userId, notificationId);
        // 先检查通知是否存在且属于该用户
        Notification notification = getById(notificationId);
        if (notification == null) {
            throw new RuntimeException("通知不存在");
        }
        if (!notification.getUserId().equals(userId)) {
            throw new RuntimeException("无权限操作该通知");
        }
        // 逻辑删除
        notification.setIsDeleted(1);
        notification.setUpdateTime(LocalDateTime.now());
        return updateById(notification);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int batchDeleteNotifications(Long userId, List<Long> notificationIds) {
        if (userId == null || notificationIds == null || notificationIds.isEmpty()) {
            throw new IllegalArgumentException("参数不能为空");
        }
        log.info("批量删除用户ID: {} 的通知，数量: {}", userId, notificationIds.size());
        // 检查通知是否都属于该用户
        List<Notification> notifications = listByIds(notificationIds);
        if (notifications.isEmpty() || notifications.size() != notificationIds.size()) {
            throw new RuntimeException("部分通知不存在");
        }
        for (Notification notification : notifications) {
            if (!notification.getUserId().equals(userId)) {
                throw new RuntimeException("无权限操作部分通知");
            }
        }
        // 批量逻辑删除
        return notificationMapper.batchDeleteByUserId(userId, notificationIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Notification createNotification(Notification notification) {
        if (notification == null || notification.getUserId() == null || notification.getType() == null 
                || notification.getContent() == null) {
            throw new IllegalArgumentException("必要参数不能为空");
        }
        // 设置默认值
        if (notification.getIsRead() == null) {
            notification.setIsRead(0);
        }
        if (notification.getIsDeleted() == null) {
            notification.setIsDeleted(0);
        }
        if (notification.getIsValid() == null) {
            notification.setIsValid(1);
        }
        if (notification.getPriority() == null) {
            notification.setPriority(0);
        }
        notification.setCreateTime(LocalDateTime.now());
        notification.setUpdateTime(LocalDateTime.now());
        
        log.info("创建通知，用户ID: {}, 类型: {}", notification.getUserId(), notification.getType());
        save(notification);
        return notification;
    }

    @Override
    public List<Notification> getNotificationsByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate, 
                                                         Integer limit, Integer page) {
        if (userId == null || startDate == null || endDate == null || limit == null || page == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        if (page < 1) {
            page = 1;
        }
        int offset = (page - 1) * limit;
        log.info("获取用户ID: {} 的通知列表，日期范围: {} 至 {}, 页码: {}, 每页数量: {}", 
                userId, startDate, endDate, page, limit);
        return notificationMapper.getNotificationsByUserIdAndDateRange(userId, startDate, endDate, limit, offset);
    }

    @Override
    public List<Notification> getNotificationsByPriority(Long userId, Integer priority, Integer limit, Integer page) {
        if (userId == null || priority == null || limit == null || page == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        if (page < 1) {
            page = 1;
        }
        int offset = (page - 1) * limit;
        log.info("获取用户ID: {} 的通知列表，优先级: {}, 页码: {}, 每页数量: {}", userId, priority, page, limit);
        return notificationMapper.getNotificationsByUserIdAndPriority(userId, priority, limit, offset);
    }

    @Override
    public List<Notification> getRecentNotifications(Long userId, Integer count) {
        if (userId == null || count == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        if (count <= 0) {
            throw new IllegalArgumentException("获取数量必须大于0");
        }
        log.info("获取用户ID: {} 的最近 {} 条通知", userId, count);
        return notificationMapper.getRecentNotifications(userId, count);
    }
}