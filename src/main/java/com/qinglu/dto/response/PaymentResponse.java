package com.qinglu.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 支付订单响应DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Schema(description = "支付订单响应数据")
public class PaymentResponse {

    @Schema(description = "支付ID", example = "1")
    private Long id;

    @Schema(description = "用户ID", example = "1")
    private Long userId;

    @Schema(description = "支付流水号", example = "20240830123456789012")
    private String orderNo;

    @Schema(description = "交易金额", example = "99.99")
    private BigDecimal amount;

    @Schema(description = "支付方式 (1:微信支付, 2:支付宝, 3:银联)", example = "1")
    private Integer paymentMethod;

    @Schema(description = "支付方式名称", example = "微信支付")
    private String paymentMethodName;

    @Schema(description = "支付状态 (0:待支付, 1:支付成功, 2:支付失败, 3:已退款)", example = "1")
    private Integer status;

    @Schema(description = "支付状态名称", example = "支付成功")
    private String statusName;

    @Schema(description = "支付类型 (0:会员订阅, 1:道具购买, 2:解锁功能, 3:其他)", example = "0")
    private Integer type;

    @Schema(description = "支付类型名称", example = "会员订阅")
    private String typeName;

    @Schema(description = "商品名称", example = "高级会员服务")
    private String productName;

    @Schema(description = "商品描述", example = "提供更多高级功能和无广告体验")
    private String productDescription;

    @Schema(description = "第三方支付交易ID", example = "wx1234567890abcdef")
    private String thirdPartyTradeNo;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "支付时间", example = "2024-08-30 12:30:45")
    private LocalDateTime paymentTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间", example = "2024-08-30 12:25:30")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新时间", example = "2024-08-30 12:30:45")
    private LocalDateTime updateTime;

    @Schema(description = "额外信息（JSON格式）", example = "{\"duration\":\"1year\",\"autoRenew\":true}")
    private String extraInfo;
}