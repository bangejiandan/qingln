package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Anniversary;
import com.qinglu.mapper.AnniversaryMapper;
import com.qinglu.service.AnniversaryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 纪念日服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnniversaryServiceImpl extends ServiceImpl<AnniversaryMapper, Anniversary> implements AnniversaryService {

    private final AnniversaryMapper anniversaryMapper;

    @Override
    public List<Anniversary> getAnniversariesByUserId(Long userId) {
        log.debug("获取用户ID为{}的所有纪念日", userId);
        return anniversaryMapper.selectByUserId(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Anniversary createAnniversary(Long userId, Anniversary anniversary) {
        log.debug("为用户ID={}创建新纪念日: {}", userId, anniversary.getTitle());
        
        // 设置用户ID
        anniversary.setUserId(userId);
        
        // 设置创建时间和更新时间
        anniversary.setCreatedAt(LocalDateTime.now());
        anniversary.setUpdatedAt(LocalDateTime.now());
        
        // 保存纪念日
        anniversaryMapper.insert(anniversary);
        
        return anniversary;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Anniversary updateAnniversary(Long userId, Long anniversaryId, Anniversary anniversary) {
        log.debug("更新用户ID={}的纪念日ID={}", userId, anniversaryId);
        
        // 检查纪念日是否存在
        Anniversary existingAnniversary = anniversaryMapper.selectById(anniversaryId);
        if (existingAnniversary == null) {
            throw new RuntimeException("纪念日不存在");
        }
        
        // 检查权限
        if (!existingAnniversary.getUserId().equals(userId)) {
            throw new RuntimeException("无权限修改该纪念日");
        }
        
        // 更新纪念日信息
        anniversary.setId(anniversaryId);
        anniversary.setUserId(userId);
        anniversary.setUpdatedAt(LocalDateTime.now());
        anniversaryMapper.updateById(anniversary);
        
        return anniversaryMapper.selectById(anniversaryId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteAnniversary(Long userId, Long anniversaryId) {
        log.debug("删除用户ID={}的纪念日ID={}", userId, anniversaryId);
        
        // 检查纪念日是否存在
        Anniversary anniversary = anniversaryMapper.selectById(anniversaryId);
        if (anniversary == null) {
            throw new RuntimeException("纪念日不存在");
        }
        
        // 检查权限
        if (!anniversary.getUserId().equals(userId)) {
            throw new RuntimeException("无权限删除该纪念日");
        }
        
        // 删除纪念日
        return anniversaryMapper.deleteById(anniversaryId) > 0;
    }

    @Override
    public List<Anniversary> getAnniversariesByDateRange(Long userId, LocalDate startDate, LocalDate endDate) {
        log.debug("获取用户ID={}在日期范围[{}, {}]内的纪念日", userId, startDate, endDate);
        return anniversaryMapper.selectByUserIdAndDateRange(userId, startDate, endDate);
    }

    @Override
    public List<Anniversary> getUpcomingAnniversaries(Long userId, int days) {
        log.debug("获取用户ID={}在未来{}天内的纪念日", userId, days);
        LocalDate endDate = LocalDate.now().plusDays(days);
        return anniversaryMapper.selectUpcomingByUserId(userId, LocalDate.now(), endDate);
    }
    
    @Override
    public List<Anniversary> getAnniversariesByUserIdWithPage(Long userId, Integer pageNum, Integer pageSize) {
        log.debug("分页获取用户ID={}的纪念日，页码={}，每页数量={}", userId, pageNum, pageSize);
        if (userId == null || pageNum <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("无效的参数");
        }
        int offset = (pageNum - 1) * pageSize;
        return anniversaryMapper.selectByUserIdWithPage(userId, pageSize, offset);
    }
    
    @Override
    public Long getAnniversariesCountByUserId(Long userId) {
        log.debug("获取用户ID={}的纪念日总数", userId);
        if (userId == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        return anniversaryMapper.countByUserId(userId);
    }
}