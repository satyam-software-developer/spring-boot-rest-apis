package com.coding.LearningRESTAPIs.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Configuration class for defining beans
@Configuration
public class MapperConfig {

    // Registers ModelMapper as a Spring Bean
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
