package com.example.school.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI schoolOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("School Schedule API")
                        .description("REST API для работы с преподавателями, классами и расписанием")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("weavr")
                                .email("tkachev.ilya76@gmail.com")));
    }
}