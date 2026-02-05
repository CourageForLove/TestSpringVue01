package com.ChIoe.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//解决跨域问题，保证前端可以访问到后端
@Configuration
public class CorsConfiguration implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")   // 允许跨域访问的路径
                .allowedOriginPatterns("*")  // 允许所有来源（Spring Boot 3 必须用这个，不能用 allowedOrigins("*")）
                .allowedMethods("GET", "HEAD", "POST", "PUT", "DELETE", "OPTIONS") // 允许请求方式
                .allowedHeaders("*")  // 允许所有请求头
                .allowCredentials(true)  // 是否允许携带 cookie
                .maxAge(3600);  // 预检请求缓存时间（秒）
    }
}