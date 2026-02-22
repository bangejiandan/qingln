package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qinglu.entity.Anniversary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * 纪念日Mapper接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
public interface AnniversaryMapper extends BaseMapper<Anniversary> {

    /**
     * 分页查询用户的纪念日
     * 
     * @param page 分页参数
     * @param userId 用户ID
     * @param type 纪念日类型 (可选)
     * @return 分页结果
     */
    IPage<Anniversary> selectByUserIdWithPage(Page<Anniversary> page, 
                                            @Param("userId") Long userId, 
                                            @Param("type") Integer type);

    /**
     * 查询即将到来的纪念日
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 纪念日列表
     */
    List<Anniversary> selectUpcomingAnniversaries(@Param("userId") Long userId,
                                                @Param("startDate") LocalDate startDate,
                                                @Param("endDate") LocalDate endDate);

    /**
     * 根据用户ID查询所有纪念日
     * 
     * @param userId 用户ID
     * @return 纪念日列表
     */
    List<Anniversary> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据用户ID和日期范围查询纪念日
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 纪念日列表
     */
    List<Anniversary> selectByUserIdAndDateRange(@Param("userId") Long userId,
                                               @Param("startDate") LocalDate startDate,
                                               @Param("endDate") LocalDate endDate);

    /**
     * 根据用户ID查询即将到来的纪念日
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 纪念日列表
     */
    List<Anniversary> selectUpcomingByUserId(@Param("userId") Long userId,
                                           @Param("startDate") LocalDate startDate,
                                           @Param("endDate") LocalDate endDate);

    /**
     * 查询用户的重要纪念日
     * 
     * @param userId 用户ID
     * @param importance 重要程度
     * @return 纪念日列表
     */
    List<Anniversary> selectByImportance(@Param("userId") Long userId, 
                                       @Param("importance") Integer importance);

    /**
     * 查询需要提醒的纪念日
     * 
     * @param reminderDate 提醒日期
     * @return 纪念日列表
     */
    List<Anniversary> selectForReminder(@Param("reminderDate") LocalDate reminderDate);
    
    /**
     * 使用pageNum和pageSize参数分页查询用户的纪念日
     * 
     * @param userId 用户ID
     * @param pageSize 每页数量
     * @param offset 偏移量
     * @return 纪念日列表
     */
    List<Anniversary> selectByUserIdWithPage(@Param("userId") Long userId, 
                                            @Param("pageSize") Integer pageSize, 
                                            @Param("offset") Integer offset);
    
    /**
     * 统计用户的纪念日总数
     * 
     * @param userId 用户ID
     * @return 纪念日总数
     */
    Long countByUserId(@Param("userId") Long userId);
}