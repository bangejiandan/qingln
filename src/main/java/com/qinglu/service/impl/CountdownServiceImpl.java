package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Countdown;
import com.qinglu.mapper.CountdownMapper;
import com.qinglu.service.CountdownService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * 倒计时服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CountdownServiceImpl extends ServiceImpl<CountdownMapper, Countdown> implements CountdownService {

    private final CountdownMapper countdownMapper;

    @Override
    public List<Countdown> getCountdownsByUserId(Long userId) {
        log.debug("获取用户ID为{}的所有倒计时", userId);
        return countdownMapper.selectByUserId(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Countdown createCountdown(Long userId, Countdown countdown) {
        log.debug("为用户ID={}创建新倒计时: {}", userId, countdown.getTitle());
        
        // 设置用户ID
        countdown.setUserId(userId);
        
        // 设置创建时间和更新时间
        countdown.setCreatedAt(LocalDateTime.now());
        countdown.setUpdatedAt(LocalDateTime.now());
        
        // 保存倒计时
        countdownMapper.insert(countdown);
        
        return countdown;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Countdown updateCountdown(Long userId, Long countdownId, Countdown countdown) {
        log.debug("更新用户ID={}的倒计时ID={}", userId, countdownId);
        
        // 检查倒计时是否存在
        Countdown existingCountdown = countdownMapper.selectById(countdownId);
        if (existingCountdown == null) {
            throw new RuntimeException("倒计时不存在");
        }
        
        // 检查权限
        if (!existingCountdown.getUserId().equals(userId)) {
            throw new RuntimeException("无权限修改该倒计时");
        }
        
        // 更新倒计时信息
        countdown.setId(countdownId);
        countdown.setUserId(userId);
        countdown.setUpdatedAt(LocalDateTime.now());
        countdownMapper.updateById(countdown);
        
        return countdownMapper.selectById(countdownId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteCountdown(Long userId, Long countdownId) {
        log.debug("删除用户ID={}的倒计时ID={}", userId, countdownId);
        
        // 检查倒计时是否存在
        Countdown countdown = countdownMapper.selectById(countdownId);
        if (countdown == null) {
            throw new RuntimeException("倒计时不存在");
        }
        
        // 检查权限
        if (!countdown.getUserId().equals(userId)) {
            throw new RuntimeException("无权限删除该倒计时");
        }
        
        // 删除倒计时
        return countdownMapper.deleteById(countdownId) > 0;
    }

    @Override
    public List<Countdown> getCountdownsByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("获取用户ID={}在日期范围[{}, {}]内的倒计时", userId, startDate, endDate);
        return countdownMapper.selectByDateRange(userId, startDate, endDate);
    }

    @Override
    public List<Countdown> getUpcomingCountdowns(Long userId, int days) {
        log.debug("获取用户ID={}在未来{}天内的倒计时", userId, days);
        LocalDateTime endDate = LocalDateTime.now().plusDays(days);
        return countdownMapper.selectUpcomingByUserId(userId, LocalDateTime.now(), endDate);
    }

    @Override
    public List<Countdown> getCountdownsByType(Long userId, Integer type) {
        log.debug("获取用户ID={}类型为{}的倒计时", userId, type);
        return countdownMapper.selectByType(userId, type);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Countdown toggleTopStatus(Long userId, Long countdownId) {
        log.debug("切换用户ID={}的倒计时ID={}的置顶状态", userId, countdownId);
        
        // 检查倒计时是否存在
        Countdown countdown = countdownMapper.selectById(countdownId);
        if (countdown == null) {
            throw new RuntimeException("倒计时不存在");
        }
        
        // 检查权限
        if (!countdown.getUserId().equals(userId)) {
            throw new RuntimeException("无权限操作该倒计时");
        }
        
        // 切换置顶状态
        countdown.setIsTop(!countdown.getIsTop());
        countdown.setUpdatedAt(LocalDateTime.now());
        countdownMapper.updateById(countdown);
        
        return countdown;
    }

    @Override
    public long calculateRemainingTime(Long countdownId) {
        log.debug("计算倒计时ID={}的剩余时间", countdownId);
        
        // 检查倒计时是否存在
        Countdown countdown = countdownMapper.selectById(countdownId);
        if (countdown == null) {
            throw new RuntimeException("倒计时不存在");
        }
        
        // 计算剩余时间（秒）
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(countdown.getTargetTime())) {
            return 0; // 已过期，剩余时间为0
        }
        
        return ChronoUnit.SECONDS.between(now, countdown.getTargetTime());
    }
}