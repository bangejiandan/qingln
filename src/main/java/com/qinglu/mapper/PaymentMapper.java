package com.qinglu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qinglu.entity.Payment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 支付Mapper接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Mapper
@Repository
public interface PaymentMapper extends BaseMapper<Payment> {

    /**
     * 根据用户ID获取支付记录列表
     * 
     * @param userId 用户ID
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByUserId(@Param("userId") Long userId, 
                                      @Param("limit") Integer limit, 
                                      @Param("offset") Integer offset);

    /**
     * 根据用户ID和支付状态获取支付记录列表
     * 
     * @param userId 用户ID
     * @param status 支付状态
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByUserIdAndStatus(@Param("userId") Long userId, 
                                              @Param("status") Integer status, 
                                              @Param("limit") Integer limit, 
                                              @Param("offset") Integer offset);

    /**
     * 根据用户ID和支付类型获取支付记录列表
     * 
     * @param userId 用户ID
     * @param type 支付类型
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByUserIdAndType(@Param("userId") Long userId, 
                                            @Param("type") Integer type, 
                                            @Param("limit") Integer limit, 
                                            @Param("offset") Integer offset);

    /**
     * 根据支付流水号查询支付记录
     * 
     * @param orderNo 支付流水号
     * @return 支付记录
     */
    Payment getPaymentByOrderNo(@Param("orderNo") String orderNo);

    /**
     * 根据第三方支付交易ID查询支付记录
     * 
     * @param thirdPartyTradeNo 第三方支付交易ID
     * @return 支付记录
     */
    Payment getPaymentByThirdPartyTradeNo(@Param("thirdPartyTradeNo") String thirdPartyTradeNo);

    /**
     * 更新支付状态
     * 
     * @param id 支付ID
     * @param status 支付状态
     * @return 更新的记录数
     */
    int updatePaymentStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 根据日期范围获取支付记录
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByDateRange(@Param("startDate") LocalDateTime startDate, 
                                        @Param("endDate") LocalDateTime endDate, 
                                        @Param("limit") Integer limit, 
                                        @Param("offset") Integer offset);

    /**
     * 获取用户支付总额
     * 
     * @param userId 用户ID
     * @return 支付总额
     */
    Double getTotalPaymentAmountByUserId(@Param("userId") Long userId);

    /**
     * 根据支付方式获取支付记录
     * 
     * @param paymentMethod 支付方式
     * @param limit 查询数量
     * @param offset 偏移量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByPaymentMethod(@Param("paymentMethod") Integer paymentMethod, 
                                           @Param("limit") Integer limit, 
                                           @Param("offset") Integer offset);

    /**
     * 统计用户在指定日期范围内的支付次数
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 支付次数
     */
    int countPaymentsByDateRange(@Param("userId") Long userId, 
                                @Param("startDate") LocalDateTime startDate, 
                                @Param("endDate") LocalDateTime endDate);
}