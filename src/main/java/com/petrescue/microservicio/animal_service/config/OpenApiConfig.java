package com.petrescue.microservicio.animal_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
            .info(new Info()
                .title("Animal Service API")
                .description("Swagger / OpenAPI - Animal Service (Pet Rescue)")
                .version("1.0"));
    }
}
