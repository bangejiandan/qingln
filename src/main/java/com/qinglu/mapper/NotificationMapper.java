package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qinglu.entity.Notification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 通知Mapper接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
@Repository
public interface NotificationMapper extends BaseMapper<Notification> {

    /**
     * 根据用户ID获取通知列表
     * 
     * @param userId 用户ID
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserId(@Param("userId") Long userId, 
                                               @Param("limit") Integer limit, 
                                               @Param("offset") Integer offset);

    /**
     * 根据用户ID和已读状态获取通知列表
     * 
     * @param userId 用户ID
     * @param isRead 是否已读（0: 未读，1: 已读）
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserIdAndIsRead(@Param("userId") Long userId, 
                                                        @Param("isRead") Integer isRead, 
                                                        @Param("limit") Integer limit, 
                                                        @Param("offset") Integer offset);

    /**
     * 根据用户ID和通知类型获取通知列表
     * 
     * @param userId 用户ID
     * @param type 通知类型
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserIdAndType(@Param("userId") Long userId, 
                                                      @Param("type") Integer type, 
                                                      @Param("limit") Integer limit, 
                                                      @Param("offset") Integer offset);

    /**
     * 更新用户所有通知为已读
     * 
     * @param userId 用户ID
     * @return 更新的记录数
     */
    int markAllAsReadByUserId(@Param("userId") Long userId);

    /**
     * 统计用户未读通知数量
     * 
     * @param userId 用户ID
     * @return 未读通知数量
     */
    int countUnreadByUserId(@Param("userId") Long userId);

    /**
     * 根据用户ID和日期范围获取通知
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserIdAndDateRange(@Param("userId") Long userId, 
                                                          @Param("startDate") LocalDateTime startDate, 
                                                          @Param("endDate") LocalDateTime endDate, 
                                                          @Param("limit") Integer limit, 
                                                          @Param("offset") Integer offset);

    /**
     * 批量删除用户的通知
     * 
     * @param userId 用户ID
     * @param notificationIds 通知ID列表
     * @return 删除的记录数
     */
    int batchDeleteByUserId(@Param("userId") Long userId, @Param("notificationIds") List<Long> notificationIds);

    /**
     * 根据用户ID和优先级获取通知
     * 
     * @param userId 用户ID
     * @param priority 优先级
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 通知列表
     */
    List<Notification> getNotificationsByUserIdAndPriority(@Param("userId") Long userId, 
                                                         @Param("priority") Integer priority, 
                                                         @Param("limit") Integer limit, 
                                                         @Param("offset") Integer offset);

    /**
     * 获取用户最近的通知
     * 
     * @param userId 用户ID
     * @param count 查询数量
     * @return 通知列表
     */
    List<Notification> getRecentNotifications(@Param("userId") Long userId, @Param("count") Integer count);
}