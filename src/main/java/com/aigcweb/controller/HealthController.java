package com.aigcweb.controller;


import com.aigcweb.common.BaseResponse;
import com.aigcweb.utils.ResultUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
@Tag(name = "健康检查")
public class HealthController {

    @GetMapping("/")
    @Operation(summary = "健康检查")
    public BaseResponse<String> healthCheck(){
        return ResultUtil.success("ok");
    }
}
