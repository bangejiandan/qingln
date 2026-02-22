package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Payment;
import com.qinglu.mapper.PaymentMapper;
import com.qinglu.service.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/**
 * 支付服务实现类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Service
public class PaymentServiceImpl extends ServiceImpl<PaymentMapper, Payment> implements PaymentService {

    private final PaymentMapper paymentMapper;
    private final Random random = new Random();

    public PaymentServiceImpl(PaymentMapper paymentMapper) {
        this.paymentMapper = paymentMapper;
    }

    @Override
    @Transactional
    public Payment createPayment(Payment payment) {
        // 生成支付流水号
        String orderNo = generateOrderNo();
        payment.setOrderNo(orderNo);
        payment.setStatus(0); // 初始状态为待支付
        payment.setCreateTime(LocalDateTime.now());
        payment.setUpdateTime(LocalDateTime.now());
        payment.setIsDeleted(0);
        
        // 保存支付记录
        save(payment);
        return payment;
    }

    @Override
    public List<Payment> getPaymentsByUserId(Long userId, Integer pageNum, Integer pageSize) {
        if (userId == null || pageNum <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        int offset = (pageNum - 1) * pageSize;
        return paymentMapper.getPaymentsByUserId(userId, pageSize, offset);
    }

    @Override
    public List<Payment> getPaymentsByUserIdAndStatus(Long userId, Integer status, Integer pageNum, Integer pageSize) {
        if (userId == null || status == null || pageNum <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        int offset = (pageNum - 1) * pageSize;
        return paymentMapper.getPaymentsByUserIdAndStatus(userId, status, pageSize, offset);
    }

    @Override
    public List<Payment> getPaymentsByUserIdAndType(Long userId, Integer type, Integer pageNum, Integer pageSize) {
        if (userId == null || type == null || pageNum <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        int offset = (pageNum - 1) * pageSize;
        return paymentMapper.getPaymentsByUserIdAndType(userId, type, pageSize, offset);
    }

    @Override
    public Payment getPaymentById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Payment ID cannot be null");
        }
        return getById(id);
    }

    @Override
    public Payment getPaymentByOrderNo(String orderNo) {
        if (orderNo == null || orderNo.isEmpty()) {
            throw new IllegalArgumentException("Order number cannot be null or empty");
        }
        return paymentMapper.getPaymentByOrderNo(orderNo);
    }

    @Override
    @Transactional
    public Payment updatePaymentStatus(Long id, Integer status) {
        if (id == null || status == null) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        
        Payment payment = getById(id);
        if (payment == null) {
            throw new RuntimeException("Payment not found");
        }
        
        payment.setStatus(status);
        payment.setUpdateTime(LocalDateTime.now());
        
        // 如果支付成功，记录支付时间
        if (status == 1) {
            payment.setPaymentTime(LocalDateTime.now());
        }
        
        updateById(payment);
        return payment;
    }

    @Override
    public List<Payment> getPaymentsByDateRange(LocalDateTime startDate, LocalDateTime endDate, Integer pageNum, Integer pageSize) {
        if (startDate == null || endDate == null || pageNum <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
        int offset = (pageNum - 1) * pageSize;
        return paymentMapper.getPaymentsByDateRange(startDate, endDate, pageSize, offset);
    }

    @Override
    public Double getTotalPaymentAmountByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        return paymentMapper.getTotalPaymentAmountByUserId(userId);
    }

    @Override
    public List<Payment> getPaymentsByPaymentMethod(Integer paymentMethod, Integer pageNum, Integer pageSize) {
        if (paymentMethod == null || pageNum <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        int offset = (pageNum - 1) * pageSize;
        return paymentMapper.getPaymentsByPaymentMethod(paymentMethod, pageSize, offset);
    }

    @Override
    public int countPaymentsByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        if (userId == null || startDate == null || endDate == null) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
        return paymentMapper.countPaymentsByDateRange(userId, startDate, endDate);
    }

    @Override
    public String generateOrderNo() {
        // 生成格式为：yyyyMMddHHmmss + 6位随机数的订单号
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String datePart = LocalDateTime.now().format(formatter);
        int randomPart = 100000 + random.nextInt(900000); // 生成6位随机数
        return datePart + randomPart;
    }

    @Override
    @Transactional
    public boolean handlePaymentCallback(String thirdPartyTradeNo, Integer paymentStatus) {
        if (thirdPartyTradeNo == null || thirdPartyTradeNo.isEmpty() || paymentStatus == null) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        
        Payment payment = paymentMapper.getPaymentByThirdPartyTradeNo(thirdPartyTradeNo);
        if (payment == null) {
            return false;
        }
        
        // 只有待支付状态才能更新为支付成功
        if (payment.getStatus() == 0) {
            payment.setStatus(paymentStatus);
            payment.setUpdateTime(LocalDateTime.now());
            if (paymentStatus == 1) {
                payment.setPaymentTime(LocalDateTime.now());
            }
            updateById(payment);
        }
        
        return true;
    }
}