package com.Empresa.Web.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.security.SecuritySchemes;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.http.HttpHeaders;

@OpenAPIDefinition(
        info = @Info(
                title = "Empresa innova",
                description = "Datos de la empresa o cliente",
                termsOfService = "https://terminos-y-condiciones.com",
                version = "",
                contact = @Contact(
                        name = "",
                        url = "",
                        email = ""
                ),
                license = @License(
                        name = "",
                        url = ""
                )
        ),
        servers = {
                @Server(
                        description = "",
                        url = ""
                ),
                @Server(
                        description = "",
                        url = ""
                )
        },
        security = @SecurityRequirement(
                name = ""
        )
)
@SecurityScheme(
        name = "",
        description = "",
        type = SecuritySchemeType.OAUTH2,
        paramName = HttpHeaders.AUTHORIZATION,
        in = SecuritySchemeIn.HEADER,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class SwaggerConfig {
}
