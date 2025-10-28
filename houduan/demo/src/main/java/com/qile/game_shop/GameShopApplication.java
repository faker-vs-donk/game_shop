package com.qile.game_shop;

import com.qile.game_shop.intercept.LoginIntercept;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
@MapperScan("com.qile.game_shop.mapper")
public class GameShopApplication implements WebMvcConfigurer {
    public static void main(String[] args) {
        SpringApplication.run(GameShopApplication.class, args);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginIntercept())

        .addPathPatterns("/**") // 添加拦截路径，这里表示拦截所有路径
        .excludePathPatterns("/login"); // 排除拦截路径，这里表示不拦截登录和静态资源
    }
}
