package com.santyman.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration 
public class OpenApiConfig {
    
    @Bean 
    public OpenAPI inventoryOpenApi(){
        return new OpenAPI().info(new Info()
        .title("Inventory Api")
        .version("V1")
        .description("API REST para el mantenimiento de productos")
        );
    }
}
