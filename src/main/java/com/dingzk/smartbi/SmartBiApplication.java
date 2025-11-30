package com.dingzk.smartbi;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.dingzk.smartbi.mapper")
public class SmartBiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartBiApplication.class, args);
    }

}
