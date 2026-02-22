package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qinglu.entity.Countdown;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 倒计时Mapper接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
public interface CountdownMapper extends BaseMapper<Countdown> {

    /**
     * 根据用户ID查询倒计时列表
     * 
     * @param userId 用户ID
     * @return 倒计时列表
     */
    List<Countdown> selectByUserId(Long userId);

    /**
     * 根据用户ID查询即将到期的倒计时（未来7天内）
     * 
     * @param userId 用户ID
     * @param now 当前时间
     * @param future 未来时间
     * @return 倒计时列表
     */
    List<Countdown> selectUpcomingByUserId(Long userId, LocalDateTime now, LocalDateTime future);

    /**
     * 根据日期范围查询倒计时
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 倒计时列表
     */
    List<Countdown> selectByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 根据类型查询倒计时
     * 
     * @param userId 用户ID
     * @param type 倒计时类型
     * @return 倒计时列表
     */
    List<Countdown> selectByType(Long userId, Integer type);

    /**
     * 查询置顶的倒计时
     * 
     * @param userId 用户ID
     * @return 倒计时列表
     */
    List<Countdown> selectTopCountdowns(Long userId);
}