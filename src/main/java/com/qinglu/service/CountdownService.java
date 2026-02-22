package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Countdown;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 倒计时服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface CountdownService extends IService<Countdown> {

    /**
     * 根据用户ID获取所有倒计时
     * 
     * @param userId 用户ID
     * @return 倒计时列表
     */
    List<Countdown> getCountdownsByUserId(Long userId);

    /**
     * 创建新的倒计时
     * 
     * @param userId 用户ID
     * @param countdown 倒计时信息
     * @return 创建的倒计时
     */
    Countdown createCountdown(Long userId, Countdown countdown);

    /**
     * 更新倒计时信息
     * 
     * @param userId 用户ID
     * @param countdownId 倒计时ID
     * @param countdown 倒计时信息
     * @return 更新后的倒计时
     */
    Countdown updateCountdown(Long userId, Long countdownId, Countdown countdown);

    /**
     * 删除倒计时
     * 
     * @param userId 用户ID
     * @param countdownId 倒计时ID
     * @return 是否删除成功
     */
    boolean deleteCountdown(Long userId, Long countdownId);

    /**
     * 获取指定日期范围内的倒计时
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 倒计时列表
     */
    List<Countdown> getCountdownsByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 获取即将到来的倒计时
     * 
     * @param userId 用户ID
     * @param days 未来几天内
     * @return 倒计时列表
     */
    List<Countdown> getUpcomingCountdowns(Long userId, int days);

    /**
     * 根据类型获取倒计时
     * 
     * @param userId 用户ID
     * @param type 倒计时类型
     * @return 倒计时列表
     */
    List<Countdown> getCountdownsByType(Long userId, Integer type);

    /**
     * 切换倒计时置顶状态
     * 
     * @param userId 用户ID
     * @param countdownId 倒计时ID
     * @return 切换后的倒计时
     */
    Countdown toggleTopStatus(Long userId, Long countdownId);

    /**
     * 计算倒计时剩余时间
     * 
     * @param countdownId 倒计时ID
     * @return 剩余时间（秒）
     */
    long calculateRemainingTime(Long countdownId);
}