package com.relatis.admin.infrastructure.handler;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceHandler implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/organization-logos/**", "/RelatisAdmin/uploads/organization-logos/**")
                .addResourceLocations("file:uploads/organization-logos/");
    }
}
