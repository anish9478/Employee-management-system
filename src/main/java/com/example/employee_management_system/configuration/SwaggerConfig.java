package com.example.employee_management_system.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI EmployeeManagementApi() {
        return new OpenAPI().info(new Info()
                .title("Employee management system API")
                .description("Rest api for Employee management system")
                .version("1.0"));
    }
}
