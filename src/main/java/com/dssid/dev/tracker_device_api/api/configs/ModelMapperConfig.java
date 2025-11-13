package com.dssid.dev.tracker_device_api.api.configs;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper instanceModelMapper() {
        return new ModelMapper();
    }
}
