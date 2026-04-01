package com.sqa.simplyrugby.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private JwtInterceptor jwtInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/user/login",
                        "/user/register",
                        "/user/resetPassword",

                        "/banner/getList",
                        "/banner/page",

                        "/product/getList",
                        "/product/getDetail",
                        "/product/getProductDetailById",
                        "/product/page",

                        "/news/getList",
                        "/news/getDetail",
                        "/news/page",

                        "/teamStanding/getList",
                        "/teamStanding/page",

                        "/playerStats/getList",
                        "/playerStats/page",
                        "/playerStats/topPoints",
                        "/playerStats/topTries",
                        "/playerStats/topTackles",

                        "/api/fixture/next",
                        "/api/fixture/list",

                        "/error"
                );
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}