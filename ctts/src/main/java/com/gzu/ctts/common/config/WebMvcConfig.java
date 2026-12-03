package com.gzu.ctts.common.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.stp.StpUtil;
import com.gzu.ctts.common.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置：注册登录拦截器
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

//    @Autowired
//    private LoginInterceptor loginInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(loginInterceptor)
//                .addPathPatterns("/**")          // 拦截所有路径
//                .excludePathPatterns(            // 排除路径（放行）
//                        "/user/login",        // 登录
//                        "/user/register",     // 注册
//                        "/user/refresh",      // 刷新 Token
//                        "/doc.html",              // Knife4j 文档入口
//                        "/swagger-ui/**",         // Swagger UI
//                        "/v3/api-docs/**",        // OpenAPI 3 文档
//                        "/webjars/**",            // 静态资源（Knife4j 依赖）
//                        "/favicon.ico",           // 图标
//                        "/error"                  // Spring Boot 错误页
//                )
//                .order(1);                        // 拦截器顺序（多个拦截器时）
//    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册 Sa-Token 拦截器，校验规则为 StpUtil.checkLogin() 登录校验。
        registry.addInterceptor(new SaInterceptor(handle -> StpUtil.checkLogin()))
                .addPathPatterns("/**")
                .excludePathPatterns("/user/login");
    }
}