package com.agence.conges.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API Gestion des Congés",
                version = "1.0.0",
                description = "API REST pour la gestion des congés annuels d'une agence de sécurité sociale",
                contact = @Contact(
                        name = "Support Technique",
                        email = "support@agence.dz"
                ),
                license = @License(
                        name = "Propriétaire",
                        url = "https://www.agence.dz"
                )
        ),
        servers = {
                @Server(
                        description = "Environnement local",
                        url = "http://localhost:8080/api"
                )
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "Authentification JWT",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenAPIConfig {
}
