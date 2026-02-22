package com.qinglu.controller;

import com.qinglu.common.ApiResult;
import com.qinglu.dto.request.PaymentRequest;
import com.qinglu.dto.response.PaymentResponse;
import com.qinglu.entity.Payment;
import com.qinglu.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 支付控制器
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@RestController
@RequestMapping("/api/payments")
@Tag(name = "支付管理", description = "支付相关接口")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    /**
     * 将Payment实体转换为PaymentResponse
     */
    private PaymentResponse convertToResponse(Payment payment) {
        if (payment == null) {
            return null;
        }
        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setUserId(payment.getUserId());
        response.setOrderNo(payment.getOrderNo());
        response.setAmount(payment.getAmount());
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setPaymentMethodName(getPaymentMethodName(payment.getPaymentMethod()));
        response.setStatus(payment.getStatus());
        response.setStatusName(getStatusName(payment.getStatus()));
        response.setType(payment.getType());
        response.setTypeName(getTypeName(payment.getType()));
        response.setProductName(payment.getProductName());
        response.setProductDescription(payment.getProductDescription());
        response.setThirdPartyTradeNo(payment.getThirdPartyTradeNo());
        response.setPaymentTime(payment.getPaymentTime());
        response.setCreateTime(payment.getCreateTime());
        response.setUpdateTime(payment.getUpdateTime());
        response.setExtraInfo(payment.getExtraInfo());
        return response;
    }

    /**
     * 获取支付方式名称
     */
    private String getPaymentMethodName(Integer paymentMethod) {
        switch (paymentMethod) {
            case 1: return "微信支付";
            case 2: return "支付宝";
            case 3: return "银联";
            default: return "未知";
        }
    }

    /**
     * 获取支付状态名称
     */
    private String getStatusName(Integer status) {
        switch (status) {
            case 0: return "待支付";
            case 1: return "支付成功";
            case 2: return "支付失败";
            case 3: return "已退款";
            default: return "未知";
        }
    }

    /**
     * 获取支付类型名称
     */
    private String getTypeName(Integer type) {
        switch (type) {
            case 0: return "会员订阅";
            case 1: return "道具购买";
            case 2: return "解锁功能";
            case 3: return "其他";
            default: return "未知";
        }
    }

    /**
     * 创建支付订单
     * 
     * @param paymentRequest 支付信息
     * @return 创建的支付订单
     */
    @PostMapping
    @Operation(
        summary = "创建支付订单", 
        description = "创建新的支付订单"
    )
    public ApiResult<PaymentResponse> createPayment(
            @Parameter(description = "支付信息", required = true) 
            @RequestBody PaymentRequest paymentRequest) {
        try {
            // 转换请求DTO为实体
            Payment payment = new Payment();
            payment.setUserId(paymentRequest.getUserId());
            payment.setAmount(paymentRequest.getAmount());
            payment.setPaymentMethod(paymentRequest.getPaymentMethod());
            payment.setType(paymentRequest.getType());
            payment.setProductName(paymentRequest.getProductName());
            payment.setProductDescription(paymentRequest.getProductDescription());
            payment.setReturnUrl(paymentRequest.getReturnUrl());
            payment.setNotifyUrl(paymentRequest.getNotifyUrl());
            payment.setExtraInfo(paymentRequest.getExtraInfo());
            
            // 创建支付记录
            Payment createdPayment = paymentService.createPayment(payment);
            
            // 转换为响应DTO
            PaymentResponse response = convertToResponse(createdPayment);
            return ApiResult.success("创建支付订单成功", response);
        } catch (Exception e) {
            return ApiResult.error("创建支付订单失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户的支付记录列表
     * 
     * @param userId 用户ID
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    @GetMapping("/user/{userId}")
    @Operation(
        summary = "获取用户支付记录", 
        description = "根据用户ID获取该用户的所有支付记录"
    )
    public ApiResult<List<PaymentResponse>> getPaymentsByUserId(
            @Parameter(description = "用户ID", required = true) @PathVariable Long userId,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            List<Payment> payments = paymentService.getPaymentsByUserId(userId, pageNum, pageSize);
            List<PaymentResponse> responses = payments.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取支付记录成功", responses);
        } catch (Exception e) {
            return ApiResult.error("获取支付记录失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户指定状态的支付记录
     * 
     * @param userId 用户ID
     * @param status 支付状态
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    @GetMapping("/user/{userId}/status/{status}")
    @Operation(
        summary = "获取用户指定状态的支付记录", 
        description = "根据用户ID和支付状态获取支付记录"
    )
    public ApiResult<List<PaymentResponse>> getPaymentsByUserIdAndStatus(
            @Parameter(description = "用户ID", required = true) @PathVariable Long userId,
            @Parameter(description = "支付状态", required = true) @PathVariable Integer status,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            List<Payment> payments = paymentService.getPaymentsByUserIdAndStatus(userId, status, pageNum, pageSize);
            List<PaymentResponse> responses = payments.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取支付记录成功", responses);
        } catch (Exception e) {
            return ApiResult.error("获取支付记录失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户指定类型的支付记录
     * 
     * @param userId 用户ID
     * @param type 支付类型
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    @GetMapping("/user/{userId}/type/{type}")
    @Operation(
        summary = "获取用户指定类型的支付记录", 
        description = "根据用户ID和支付类型获取支付记录"
    )
    public ApiResult<List<PaymentResponse>> getPaymentsByUserIdAndType(
            @Parameter(description = "用户ID", required = true) @PathVariable Long userId,
            @Parameter(description = "支付类型", required = true) @PathVariable Integer type,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            List<Payment> payments = paymentService.getPaymentsByUserIdAndType(userId, type, pageNum, pageSize);
            List<PaymentResponse> responses = payments.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取支付记录成功", responses);
        } catch (Exception e) {
            return ApiResult.error("获取支付记录失败: " + e.getMessage());
        }
    }

    /**
     * 获取支付订单详情
     * 
     * @param id 支付ID
     * @return 支付订单详情
     */
    @GetMapping("/{id}")
    @Operation(
        summary = "获取支付订单详情", 
        description = "根据支付ID获取支付订单的详细信息"
    )
    public ApiResult<PaymentResponse> getPaymentById(
            @Parameter(description = "支付ID", required = true) @PathVariable Long id) {
        try {
            Payment payment = paymentService.getPaymentById(id);
            if (payment != null) {
                PaymentResponse response = convertToResponse(payment);
                return ApiResult.success("获取支付订单详情成功", response);
            } else {
                return ApiResult.notFound("支付订单不存在");
            }
        } catch (Exception e) {
            return ApiResult.error("获取支付订单详情失败: " + e.getMessage());
        }
    }

    /**
     * 根据订单号查询支付记录
     * 
     * @param orderNo 订单号
     * @return 支付记录
     */
    @GetMapping("/order/{orderNo}")
    @Operation(
        summary = "根据订单号查询支付记录", 
        description = "根据订单号查询支付记录"
    )
    public ApiResult<PaymentResponse> getPaymentByOrderNo(
            @Parameter(description = "订单号", required = true) @PathVariable String orderNo) {
        try {
            Payment payment = paymentService.getPaymentByOrderNo(orderNo);
            if (payment != null) {
                PaymentResponse response = convertToResponse(payment);
                return ApiResult.success("查询支付记录成功", response);
            } else {
                return ApiResult.notFound("支付记录不存在");
            }
        } catch (Exception e) {
            return ApiResult.error("查询支付记录失败: " + e.getMessage());
        }
    }

    /**
     * 更新支付状态
     * 
     * @param id 支付ID
     * @param status 支付状态
     * @return 更新后的支付记录
     */
    @PutMapping("/{id}/status")
    @Operation(
        summary = "更新支付状态", 
        description = "更新支付订单的状态"
    )
    public ApiResult<PaymentResponse> updatePaymentStatus(
            @Parameter(description = "支付ID", required = true) @PathVariable Long id,
            @Parameter(description = "支付状态", required = true) @RequestParam Integer status) {
        try {
            Payment updatedPayment = paymentService.updatePaymentStatus(id, status);
            PaymentResponse response = convertToResponse(updatedPayment);
            return ApiResult.success("更新支付状态成功", response);
        } catch (Exception e) {
            return ApiResult.error("更新支付状态失败: " + e.getMessage());
        }
    }

    /**
     * 根据日期范围查询支付记录
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    @GetMapping("/date-range")
    @Operation(
        summary = "根据日期范围查询支付记录", 
        description = "根据日期范围查询支付记录"
    )
    public ApiResult<List<PaymentResponse>> getPaymentsByDateRange(
            @Parameter(description = "开始日期", required = true) @RequestParam String startDate,
            @Parameter(description = "结束日期", required = true) @RequestParam String endDate,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime start = LocalDateTime.parse(startDate, formatter);
            LocalDateTime end = LocalDateTime.parse(endDate, formatter);
            
            List<Payment> payments = paymentService.getPaymentsByDateRange(start, end, pageNum, pageSize);
            List<PaymentResponse> responses = payments.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取支付记录成功", responses);
        } catch (Exception e) {
            return ApiResult.error("获取支付记录失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户支付总额
     * 
     * @param userId 用户ID
     * @return 用户支付总额
     */
    @GetMapping("/user/{userId}/total-amount")
    @Operation(
        summary = "获取用户支付总额", 
        description = "获取指定用户的支付总额"
    )
    public ApiResult<Map<String, Double>> getTotalPaymentAmountByUserId(
            @Parameter(description = "用户ID", required = true) @PathVariable Long userId) {
        try {
            Double totalAmount = paymentService.getTotalPaymentAmountByUserId(userId);
            Map<String, Double> result = new HashMap<>();
            result.put("totalAmount", totalAmount != null ? totalAmount : 0.0);
            return ApiResult.success("获取支付总额成功", result);
        } catch (Exception e) {
            return ApiResult.error("获取支付总额失败: " + e.getMessage());
        }
    }

    /**
     * 根据支付方式查询支付记录
     * 
     * @param paymentMethod 支付方式
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 支付记录列表
     */
    @GetMapping("/payment-method/{paymentMethod}")
    @Operation(
        summary = "根据支付方式查询支付记录", 
        description = "根据支付方式查询支付记录"
    )
    public ApiResult<List<PaymentResponse>> getPaymentsByPaymentMethod(
            @Parameter(description = "支付方式", required = true) @PathVariable Integer paymentMethod,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            List<Payment> payments = paymentService.getPaymentsByPaymentMethod(paymentMethod, pageNum, pageSize);
            List<PaymentResponse> responses = payments.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
            return ApiResult.success("获取支付记录成功", responses);
        } catch (Exception e) {
            return ApiResult.error("获取支付记录失败: " + e.getMessage());
        }
    }

    /**
     * 统计用户在指定日期范围内的支付次数
     * 
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 支付次数
     */
    @GetMapping("/user/{userId}/count")
    @Operation(
        summary = "统计用户支付次数", 
        description = "统计用户在指定日期范围内的支付次数"
    )
    public ApiResult<Map<String, Integer>> countPaymentsByDateRange(
            @Parameter(description = "用户ID", required = true) @PathVariable Long userId,
            @Parameter(description = "开始日期", required = true) @RequestParam String startDate,
            @Parameter(description = "结束日期", required = true) @RequestParam String endDate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime start = LocalDateTime.parse(startDate, formatter);
            LocalDateTime end = LocalDateTime.parse(endDate, formatter);
            
            int count = paymentService.countPaymentsByDateRange(userId, start, end);
            Map<String, Integer> result = new HashMap<>();
            result.put("count", count);
            return ApiResult.success("统计支付次数成功", result);
        } catch (Exception e) {
            return ApiResult.error("统计支付次数失败: " + e.getMessage());
        }
    }

    /**
     * 支付回调接口
     * 
     * @param thirdPartyTradeNo 第三方交易ID
     * @param paymentStatus 支付状态
     * @return 处理结果
     */
    @PostMapping("/callback")
    @Operation(
        summary = "支付回调接口", 
        description = "处理第三方支付平台的回调通知"
    )
    public ApiResult<Map<String, Boolean>> paymentCallback(
            @Parameter(description = "第三方交易ID", required = true) @RequestParam String thirdPartyTradeNo,
            @Parameter(description = "支付状态", required = true) @RequestParam Integer paymentStatus) {
        try {
            boolean result = paymentService.handlePaymentCallback(thirdPartyTradeNo, paymentStatus);
            Map<String, Boolean> response = new HashMap<>();
            response.put("success", result);
            return ApiResult.success("支付回调处理成功", response);
        } catch (Exception e) {
            return ApiResult.error("支付回调处理失败: " + e.getMessage());
        }
    }
}