package com.aigcweb.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
public class DeleteRequest implements Serializable {

    private static final long serialVersionUID = 2437730704158761408L;
    /**
     * id
     */
    @Schema(description = "删除的Id")
    private Long id;
    
}
