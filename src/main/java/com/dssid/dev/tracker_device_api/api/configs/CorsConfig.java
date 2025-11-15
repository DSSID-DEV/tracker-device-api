package com.dssid.dev.tracker_device_api.api.configs;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import static com.dssid.dev.tracker_device_api.api.configs.ApiConstants.*;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry
                .addMapping("/**")
                .maxAge(1_000)
                .allowedMethods("*")
                .allowedMethods("*")
                .allowCredentials(true)
                .allowedOriginPatterns("*")
                .allowedHeaders(CLIENT_ID, CONTENT_TYPE, AUTHORIZATION);
    }
}
