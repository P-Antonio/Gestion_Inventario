package com.Keycloak.Oauth2.Config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties (prefix = "jwt.oauth2.converter")
@Getter
@Setter
public class JwtConverterProperties {

    private String atributosPrincipales;
    private String resourceId;

    public String getAtributosPrincipales() {
        return atributosPrincipales;
    }

    public void setAtributosPrincipales(String atributosPrincipales) {
        this.atributosPrincipales = atributosPrincipales;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }
}
