package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Anniversary;
import java.time.LocalDate;
import java.util.List;

/**
 * 纪念日服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface AnniversaryService extends IService<Anniversary> {

    /**
     * 根据用户ID获取所有纪念日
     * 
     * @param userId 用户ID
     * @return 纪念日列表
     */
    List<Anniversary> getAnniversariesByUserId(Long userId);

    /**
     * 创建新的纪念日
     * 
     * @param userId 用户ID
     * @param anniversary 纪念日信息
     * @return 创建的纪念日
     */
    Anniversary createAnniversary(Long userId, Anniversary anniversary);

    /**
     * 更新纪念日信息
     * 
     * @param userId 用户ID
     * @param anniversaryId 纪念日ID
     * @param anniversary 纪念日信息
     * @return 更新后的纪念日
     */
    Anniversary updateAnniversary(Long userId, Long anniversaryId, Anniversary anniversary);

    /**
     * 删除纪念日
     * 
     * @param userId 用户ID
     * @param anniversaryId 纪念日ID
     * @return 是否删除成功
     */
    boolean deleteAnniversary(Long userId, Long anniversaryId);

    /**
     * 获取指定日期范围内的纪念日
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 纪念日列表
     */
    List<Anniversary> getAnniversariesByDateRange(Long userId, LocalDate startDate, LocalDate endDate);

    /**
     * 获取即将到来的纪念日
     * 
     * @param userId 用户ID
     * @param days 未来几天内
     * @return 纪念日列表
     */
    List<Anniversary> getUpcomingAnniversaries(Long userId, int days);
    
    /**
     * 分页获取用户的纪念日
     * 
     * @param userId 用户ID
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 纪念日列表
     */
    List<Anniversary> getAnniversariesByUserIdWithPage(Long userId, Integer pageNum, Integer pageSize);
    
    /**
     * 获取用户的纪念日总数
     * 
     * @param userId 用户ID
     * @return 纪念日总数
     */
    Long getAnniversariesCountByUserId(Long userId);
}