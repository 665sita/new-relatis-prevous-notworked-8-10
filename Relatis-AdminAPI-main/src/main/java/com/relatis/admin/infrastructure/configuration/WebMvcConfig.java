package com.relatis.admin.infrastructure.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.nio.file.Paths;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Serve files from uploads directory
        String uploadPath = Paths.get("uploads").toAbsolutePath().normalize().toUri().toString();
        
        // For uploads, no caching - always serve fresh from server
        // Frontend adds unique query params (v, t, r) to force fresh requests
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(uploadPath)
                .setCachePeriod(0); // No caching - always serve fresh files
        
        System.out.println("Configured static resource handler for uploads at: " + uploadPath);
        System.out.println("Cache policy: DISABLED (0 seconds) - always serve fresh files");
    }
}
