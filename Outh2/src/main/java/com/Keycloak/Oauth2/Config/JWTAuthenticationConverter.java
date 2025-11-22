package com.Keycloak.Oauth2.Config;

import com.nimbusds.jwt.JWTClaimNames;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Stream;

@Component
public class JWTAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
    private final JwtConverterProperties properties;

    public JWTAuthenticationConverter(JwtConverterProperties properties) {
        this.properties = properties;
    }

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Collection<GrantedAuthority> authorities = Stream.concat(jwtGrantedAuthoritiesConverter.convert(jwt)
                .stream(), extraerRoles(jwt).stream()).toList();
        return new JwtAuthenticationToken(jwt, authorities, getPrincipalName(jwt));
    }


    private Collection<? extends GrantedAuthority> extraerRoles(Jwt jwt){
        Map<String, Object> resourceAccess;
        Map<String, Object> resource;
        Collection<String> resourceRoles;

        if(jwt.getClaim("resourse_access")== null){
            return List.of();
        }
        resourceAccess = jwt.getClaim("resource_access");

        if (resourceAccess.get(properties.getResourceId()) == null) {
            return List.of();
        }
        resource = (Map<String, Object>) resourceAccess.get(properties.getResourceId());

        if (resource.get("roles") == null) {
            return List.of();
        }
        resourceRoles = (Collection<String>) resource.get("roles");

        return resourceRoles.stream()
                .map(role -> new SimpleGrantedAuthority("Role_".concat(role)))
                .toList();

    }
    private String getPrincipalName(Jwt jwt) {
        String claimName = JWTClaimNames.SUBJECT;
        if (properties.getAtributosPrincipales()!= null) {
            claimName = properties.getAtributosPrincipales();
        }

        return jwt.getClaim(claimName);
    }
}
