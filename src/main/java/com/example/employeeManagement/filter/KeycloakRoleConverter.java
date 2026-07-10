package com.example.employeeManagement.filter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class KeycloakRoleConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final JwtGrantedAuthoritiesConverter defaultAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        // Extract default scopes (e.g., SCOPE_profile, SCOPE_email)
        Collection<GrantedAuthority> authorities = defaultAuthoritiesConverter.convert(jwt);

        // Extract Keycloak realm roles
        Map<String, Object> realmAccess = jwt.getClaim("realm_access");
        if (realmAccess != null && realmAccess.containsKey("roles")) {
            Collection<String> roles = (Collection<String>) realmAccess.get("roles");

            Set<SimpleGrantedAuthority> keycloakAuthorities = roles.stream()
                    .map(SimpleGrantedAuthority::new) // e.g. "ROLE_ADMIN"
                    .collect(Collectors.toSet());

            authorities = Stream.concat(authorities.stream(), keycloakAuthorities.stream())
                    .collect(Collectors.toSet());
        }

        return new JwtAuthenticationToken(jwt, authorities);
    }
}

