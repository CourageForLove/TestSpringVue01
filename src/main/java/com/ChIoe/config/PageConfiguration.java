package com.ChIoe.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 分页插件配置类
 * 确保分页功能正常工作
 */
@Configuration
public class PageConfiguration {

    /**
     * 配置 MyBatis-Plus 拦截器
     * @return MybatisPlusInterceptor
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        // 创建 MyBatis-Plus 拦截器
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();

        // 创建分页拦截器
        PaginationInnerInterceptor paginationInnerInterceptor = new PaginationInnerInterceptor();
        paginationInnerInterceptor.setDbType(DbType.MYSQL); // 数据库类型
        paginationInnerInterceptor.setOverflow(true);       // 超过最大页数回到首页
        paginationInnerInterceptor.setMaxLimit(1000L);      // 单页最大记录数

        // 添加分页拦截器到总拦截器中
        interceptor.addInnerInterceptor(paginationInnerInterceptor);

        return interceptor;
    }
}
