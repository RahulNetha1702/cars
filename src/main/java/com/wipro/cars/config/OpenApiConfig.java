package com.wipro.cars.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI crimeAnalysisOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Crime Analysis and Reporting System API")
                .description("REST APIs for incidents, evidence, status updates, and reports.")
                .version("1.0.0")
                .contact(new Contact().name("Wipro Capstone Team")));
    }
}
