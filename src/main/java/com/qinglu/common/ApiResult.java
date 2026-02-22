package com.qinglu.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 统一API响应结果
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "统一API响应结果")
public class ApiResult<T> {

    /**
     * 响应码
     */
    @Schema(description = "响应码 (200:成功, 400:参数错误, 401:未授权, 404:未找到, 500:服务器错误)", example = "200")
    private Integer code;

    /**
     * 响应消息
     */
    @Schema(description = "响应消息", example = "操作成功")
    private String message;

    /**
     * 响应数据
     */
    @Schema(description = "响应数据")
    private T data;

    /**
     * 时间戳
     */
    @Schema(description = "时间戳", example = "1693402800000")
    private Long timestamp;

    /**
     * 成功响应
     * 
     * @param data 数据
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> success(T data) {
        return new ApiResult<>(200, "操作成功", data, System.currentTimeMillis());
    }

    /**
     * 成功响应 (无数据)
     * 
     * @param message 消息
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> success(String message) {
        return new ApiResult<>(200, message, null, System.currentTimeMillis());
    }

    /**
     * 成功响应 (自定义消息)
     * 
     * @param message 消息
     * @param data 数据
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> success(String message, T data) {
        return new ApiResult<>(200, message, data, System.currentTimeMillis());
    }

    /**
     * 失败响应
     * 
     * @param message 错误消息
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> error(String message) {
        return new ApiResult<>(500, message, null, System.currentTimeMillis());
    }

    /**
     * 失败响应 (自定义错误码)
     * 
     * @param code 错误码
     * @param message 错误消息
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> error(Integer code, String message) {
        return new ApiResult<>(code, message, null, System.currentTimeMillis());
    }

    /**
     * 参数错误响应
     * 
     * @param message 错误消息
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> badRequest(String message) {
        return new ApiResult<>(400, message, null, System.currentTimeMillis());
    }

    /**
     * 未授权响应
     * 
     * @param message 错误消息
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> unauthorized(String message) {
        return new ApiResult<>(401, message, null, System.currentTimeMillis());
    }

    /**
     * 禁止访问响应
     * 
     * @param message 错误消息
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> forbidden(String message) {
        return new ApiResult<>(403, message, null, System.currentTimeMillis());
    }

    /**
     * 资源不存在响应
     * 
     * @param message 错误消息
     * @param <T> 数据类型
     * @return API响应结果
     */
    public static <T> ApiResult<T> notFound(String message) {
        return new ApiResult<>(404, message, null, System.currentTimeMillis());
    }
}