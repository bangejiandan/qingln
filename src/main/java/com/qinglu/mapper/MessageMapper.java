package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qinglu.entity.Message;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 留言Mapper接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
public interface MessageMapper extends BaseMapper<Message> {

    /**
     * 分页查询留言列表
     * 
     * @param page 分页参数
     * @param type 留言类型 (可选)
     * @param senderId 发送者ID (可选)
     * @param receiverId 接收者ID (可选)
     * @return 分页结果
     */
    IPage<Message> selectWithPage(Page<Message> page,
                                @Param("type") Integer type,
                                @Param("senderId") Long senderId,
                                @Param("receiverId") Long receiverId);

    /**
     * 查询用户的留言统计
     * 
     * @param userId 用户ID
     * @return 留言统计信息
     */
    Integer selectMessageCountByUserId(@Param("userId") Long userId);

    /**
     * 查询热门留言 (按点赞数排序)
     * 
     * @param limit 限制数量
     * @return 留言列表
     */
    List<Message> selectPopularMessages(@Param("limit") Integer limit);

    /**
     * 更新留言点赞数
     * 
     * @param messageId 留言ID
     * @param increment 增量 (可为负数)
     * @return 影响行数
     */
    int updateLikeCount(@Param("messageId") Long messageId, @Param("increment") Integer increment);

    /**
     * 更新留言回复数
     * 
     * @param messageId 留言ID
     * @param increment 增量 (可为负数)
     * @return 影响行数
     */
    int updateReplyCount(@Param("messageId") Long messageId, @Param("increment") Integer increment);
}