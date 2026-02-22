package com.qinglu.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 创建支付订单请求DTO
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@Schema(description = "创建支付订单请求数据")
public class PaymentRequest {

    @Schema(description = "用户ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long userId;

    @Schema(description = "交易金额", example = "99.99", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal amount;

    @Schema(description = "支付方式 (1:微信支付, 2:支付宝, 3:银联)", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer paymentMethod;

    @Schema(description = "支付类型 (0:会员订阅, 1:道具购买, 2:解锁功能, 3:其他)", example = "0", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer type;

    @Schema(description = "商品名称", example = "高级会员服务", requiredMode = Schema.RequiredMode.REQUIRED)
    private String productName;

    @Schema(description = "商品描述", example = "提供更多高级功能和无广告体验")
    private String productDescription;

    @Schema(description = "支付完成后跳转的URL", example = "https://example.com/payment/success")
    private String returnUrl;

    @Schema(description = "异步通知URL", example = "https://example.com/api/payments/callback")
    private String notifyUrl;

    @Schema(description = "额外信息（JSON格式）", example = "{\"duration\":\"1year\",\"autoRenew\":true}")
    private String extraInfo;
}