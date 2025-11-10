package com.tixnow.clientApp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final LoginRequiredInterceptor loginRequiredInterceptor;
    private final SeatPageStateInterceptor seatPageStateInterceptor;

    public WebConfig(LoginRequiredInterceptor loginRequiredInterceptor,
            SeatPageStateInterceptor seatPageStateInterceptor) {
        this.loginRequiredInterceptor = loginRequiredInterceptor;
        this.seatPageStateInterceptor = seatPageStateInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(seatPageStateInterceptor)
                .addPathPatterns("/movie/**/seats");

        registry.addInterceptor(loginRequiredInterceptor)
                .addPathPatterns("/movie/**/seats/**", "/receipt/**", "/booking/**");

        registry.addInterceptor(new AdminRequiredInterceptor())
                .addPathPatterns("/dashboard/**")
                .excludePathPatterns(
                        "/admin/login",
                        "/auth/**",
                        "/css/**",
                        "/js/**",
                        "/img/**",
                        "/webjars/**");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
    }
}
