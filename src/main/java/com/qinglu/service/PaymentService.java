package com.qinglu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qinglu.entity.Payment;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 支付服务接口
 * 
 * @author qinglu
 * @since 2024-08-30
 */
public interface PaymentService extends IService<Payment> {

    /**
     * 创建支付记录
     * 
     * @param payment 支付信息
     * @return 创建的支付记录
     */
    Payment createPayment(Payment payment);

    /**
     * 根据用户ID获取支付记录列表
     * 
     * @param userId 用户ID
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByUserId(Long userId, Integer pageNum, Integer pageSize);

    /**
     * 根据用户ID和支付状态获取支付记录列表
     * 
     * @param userId 用户ID
     * @param status 支付状态
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByUserIdAndStatus(Long userId, Integer status, Integer pageNum, Integer pageSize);

    /**
     * 根据用户ID和支付类型获取支付记录列表
     * 
     * @param userId 用户ID
     * @param type 支付类型
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByUserIdAndType(Long userId, Integer type, Integer pageNum, Integer pageSize);

    /**
     * 根据支付ID获取支付记录详情
     * 
     * @param id 支付ID
     * @return 支付记录
     */
    Payment getPaymentById(Long id);

    /**
     * 根据支付流水号查询支付记录
     * 
     * @param orderNo 支付流水号
     * @return 支付记录
     */
    Payment getPaymentByOrderNo(String orderNo);

    /**
     * 更新支付状态
     * 
     * @param id 支付ID
     * @param status 支付状态
     * @return 更新的支付记录
     */
    Payment updatePaymentStatus(Long id, Integer status);

    /**
     * 根据日期范围获取支付记录
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByDateRange(LocalDateTime startDate, LocalDateTime endDate, Integer pageNum, Integer pageSize);

    /**
     * 获取用户支付总额
     * 
     * @param userId 用户ID
     * @return 支付总额
     */
    Double getTotalPaymentAmountByUserId(Long userId);

    /**
     * 根据支付方式获取支付记录
     * 
     * @param paymentMethod 支付方式
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    List<Payment> getPaymentsByPaymentMethod(Integer paymentMethod, Integer pageNum, Integer pageSize);

    /**
     * 统计用户在指定日期范围内的支付次数
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 支付次数
     */
    int countPaymentsByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 生成支付流水号
     * 
     * @return 支付流水号
     */
    String generateOrderNo();

    /**
     * 处理支付回调
     * 
     * @param thirdPartyTradeNo 第三方支付交易ID
     * @param paymentStatus 支付状态
     * @return 处理结果
     */
    boolean handlePaymentCallback(String thirdPartyTradeNo, Integer paymentStatus);
}