package com.ed.your_safety_24.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.info.Contact;

@OpenAPIDefinition(
        info = @Info(
                title = "Your Safety 24 REST API",
                version = "v1",
                description = "Backend REST endpoints for interactive educational platform Your Safety 24",
                license = @License(name = "MIT License"),
                contact = @Contact(name = "Development team", email = "info@yoursafety24.com")
        )
)
public class OpenApiConfig {
    
}
