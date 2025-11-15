package org.example.assmsof3022.web;


import org.example.assmsof3022.web.SessionInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SessionInterceptor())
                .addPathPatterns("/calendar", "/calendar/**", "/api/**")
                .excludePathPatterns(
                        "/login", "/api/login", "/api/public/**",
                        "/css/**", "/js/**", "/webjars/**", "/favicon.ico", "/error"
                );
    }


    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/calendar").setViewName("calendar");
    }
}