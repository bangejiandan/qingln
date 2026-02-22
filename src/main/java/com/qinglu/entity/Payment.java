package com.qinglu.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 支付实体类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "payment")
public class Payment {

    /**
     * 支付ID，主键
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @TableId(type = IdType.AUTO)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 用户ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;

    /**
     * 支付流水号
     */
    @Column(name = "order_no", nullable = false, length = 50)
    private String orderNo;

    /**
     * 交易金额
     */
    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    /**
     * 支付方式
     * 1: 微信支付
     * 2: 支付宝
     * 3: 银联
     */
    @Column(name = "payment_method", nullable = false)
    private Integer paymentMethod;

    /**
     * 支付状态
     * 0: 待支付
     * 1: 支付成功
     * 2: 支付失败
     * 3: 已退款
     */
    @Column(name = "status", nullable = false)
    private Integer status;

    /**
     * 支付类型
     * 0: 会员订阅
     * 1: 道具购买
     * 2: 解锁功能
     * 3: 其他
     */
    @Column(name = "type", nullable = false)
    private Integer type;

    /**
     * 商品名称
     */
    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    /**
     * 商品描述
     */
    @Column(name = "product_description", length = 500)
    private String productDescription;

    /**
     * 第三方支付交易ID
     */
    @Column(name = "third_party_trade_no", length = 100)
    private String thirdPartyTradeNo;

    /**
     * 支付时间
     */
    @Column(name = "payment_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime paymentTime;

    /**
     * 创建时间
     */
    @Column(name = "create_time", nullable = false, updatable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Column(name = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标志
     * 0: 未删除
     * 1: 已删除
     */
    @Column(name = "is_deleted", nullable = false)
    @TableLogic
    private Integer isDeleted;

    /**
     * 支付IP
     */
    @Column(name = "ip", length = 50)
    private String ip;

    /**
     * 额外信息（JSON格式）
     */
    @Column(name = "extra_info", columnDefinition = "JSON")
    private String extraInfo;

    /**
     * 支付完成后跳转的URL
     */
    @Column(name = "return_url", length = 500)
    private String returnUrl;

    /**
     * 异步通知URL
     */
    @Column(name = "notify_url", length = 500)
    private String notifyUrl;
}