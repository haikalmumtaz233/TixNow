// ===== src/main/java/com/tixnow/clientApp/config/WebConfig.java
package com.tixnow.clientApp.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final LoginRequiredInterceptor loginRequiredInterceptor;
    private final SeatPageStateInterceptor seatPageStateInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(seatPageStateInterceptor)
                .addPathPatterns("/movie/**/seats");

        registry.addInterceptor(loginRequiredInterceptor)
                .addPathPatterns("/movie/**/seats/**", "/receipt/**", "/booking/**");
    }
}
