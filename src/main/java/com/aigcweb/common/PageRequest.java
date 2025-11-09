package com.aigcweb.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
public class PageRequest implements Serializable {

    private static final long serialVersionUID = -6166249696385477498L;
    /**
     * 当前页号
     */
    @Schema(description = "当前页号")
    private long current = 1;

    /**
     * 页面大小
     */
    @Schema(description = "页面大小")
    private long pageSize = 10;

    /**
     * 排序字段
     */
    @Schema(description = "排序字段")
    private String sortField;

    /**
     * 排序顺序（默认降序）
     */
    @Schema(description = "排序顺序（默认降序）")
    private String sortOrder = "descend";
}
