package com.upiiz.ETS.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Mascotas",
                version = "1.0.0",
                description = "API REST para gestionar mascotas con autenticacion JWT y documentacion Swagger.",
                contact = @Contact(name = "UPIIZ")
        )
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT obtenido desde /api/auth/login",
        scheme = "bearer",
        bearerFormat = "JWT",
        type = SecuritySchemeType.HTTP,
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}
