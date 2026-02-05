package com.ChIoe;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ChIoe.mapper")
public class TestSpringVueApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestSpringVueApplication.class, args);
    }

}
