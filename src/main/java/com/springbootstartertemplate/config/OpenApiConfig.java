package com.springbootstartertemplate.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Springdoc OpenAPI 3 configuration.
 *
 * Swagger UI: /swagger-ui.html  (configured in application.properties)
 * API docs:   /v3/api-docs
 *
 * Secured endpoints must declare @SecurityRequirement(name = "bearerAuth")
 * at class or method level to show the lock icon in Swagger UI.
 *
 * TODO: Update title, version, and description per project.
 */
@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "App API",
        version = "1.0",
        description = "Spring Boot starter template API"
    )
)
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)
public class OpenApiConfig {
}
