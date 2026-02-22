package com.qinglu.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * 分页结果封装类
 * 
 * @author qinglu
 * @since 2024-09-01
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "分页结果")
public class PageResult<T> {

    /**
     * 当前页码
     */
    @Schema(description = "当前页码", example = "1")
    private Integer pageNum;

    /**
     * 每页数量
     */
    @Schema(description = "每页数量", example = "10")
    private Integer pageSize;

    /**
     * 总记录数
     */
    @Schema(description = "总记录数", example = "100")
    private Long total;

    /**
     * 总页数
     */
    @Schema(description = "总页数", example = "10")
    private Integer pages;

    /**
     * 数据列表
     */
    @Schema(description = "数据列表")
    private List<T> list;

    /**
     * 是否有下一页
     */
    @Schema(description = "是否有下一页", example = "true")
    private Boolean hasNextPage;

    /**
     * 是否有上一页
     */
    @Schema(description = "是否有上一页", example = "false")
    private Boolean hasPreviousPage;

    /**
     * 构建分页结果
     * 
     * @param list 数据列表
     * @param pageNum 当前页码
     * @param pageSize 每页数量
     * @param total 总记录数
     * @param <T> 数据类型
     * @return 分页结果
     */
    public static <T> PageResult<T> build(List<T> list, Integer pageNum, Integer pageSize, Long total) {
        Integer pages = total == 0 ? 1 : (int) Math.ceil((double) total / pageSize);
        Boolean hasNextPage = pageNum < pages;
        Boolean hasPreviousPage = pageNum > 1;
        return new PageResult<>(pageNum, pageSize, total, pages, list, hasNextPage, hasPreviousPage);
    }
}