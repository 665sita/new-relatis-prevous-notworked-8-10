package com.relatis.admin.infrastructure.handler;


import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.relatis.admin.infrastructure.adapter.user.TokenValidatonAdapter;
/**
 * This class is responsible to register the interceptor.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */

@Component
public class HandlerManager implements WebMvcConfigurer {

    private TokenValidatonAdapter tokenValidatonAdapter;

    public HandlerManager(TokenValidatonAdapter tokenValidatonAdapter) {
        this.tokenValidatonAdapter = tokenValidatonAdapter;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //registry.addInterceptor(tokenValidatonAdapter);
    }
}
