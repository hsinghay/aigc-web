package com.aigcweb;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@MapperScan("com.aigcweb.mapper")
@EnableAspectJAutoProxy
public class AigcWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(AigcWebApplication.class, args);
    }

}
