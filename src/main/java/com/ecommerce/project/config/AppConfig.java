package com.ecommerce.project.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration                  //Spring process this class , Because we have marked it with @Configuration.
public class AppConfig {

    @Bean       //Register the object returned by this method in Spring's IoC container.
    public ModelMapper modelMapper(){   //Spring Framework calls this method when it processes your configuration class during application startup.
        return new ModelMapper();
    }
}
