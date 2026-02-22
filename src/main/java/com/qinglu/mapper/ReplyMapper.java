package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qinglu.entity.Reply;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 回复Mapper接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
public interface ReplyMapper extends BaseMapper<Reply> {

    /**
     * 分页查询留言的回复列表
     * 
     * @param page 分页参数
     * @param messageId 留言ID
     * @return 分页结果
     */
    IPage<Reply> selectByMessageIdWithPage(Page<Reply> page, @Param("messageId") Long messageId);

    /**
     * 查询留言的回复列表
     * 
     * @param messageId 留言ID
     * @return 回复列表
     */
    List<Reply> selectByMessageId(@Param("messageId") Long messageId);

    /**
     * 统计留言的回复数量
     * 
     * @param messageId 留言ID
     * @return 回复数量
     */
    Integer countByMessageId(@Param("messageId") Long messageId);

    /**
     * 更新回复点赞数
     * 
     * @param replyId 回复ID
     * @param increment 增量 (可为负数)
     * @return 影响行数
     */
    int updateLikeCount(@Param("replyId") Long replyId, @Param("increment") Integer increment);

    /**
     * 批量删除留言的所有回复
     * 
     * @param messageId 留言ID
     * @return 影响行数
     */
    int deleteByMessageId(@Param("messageId") Long messageId);
}