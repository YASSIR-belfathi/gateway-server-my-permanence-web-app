package gateway_server.gateway_server.config;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotNull;
import reactor.core.publisher.Mono;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimNames;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;

@Component
public class JwtConverter implements Converter<Jwt, Mono<AbstractAuthenticationToken>> {

    private final JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();

    private String preferred_name = "preferred_username";

    public Mono<AbstractAuthenticationToken> convert(@NotNull Jwt jwt) {
        Collection<GrantedAuthority> authorities = Stream.concat(jwtGrantedAuthoritiesConverter.convert(jwt).stream(),
                extractRole(jwt).stream()).collect(Collectors.toSet());

        return Mono.just(new JwtAuthenticationToken(
                jwt,
                authorities,
                getPreferredName(jwt)));
    }

    public String getPreferredName(Jwt jwt) {
        String claimName = JwtClaimNames.SUB;

        if (preferred_name != null) {
            claimName = preferred_name;
        }

        return claimName;
    }

    public Collection<? extends GrantedAuthority> extractRole(Jwt jwt) {

        Map<String, Object> resource_access;
        Map<String, Object> realm;
        Collection<String> roles;

        if (jwt.getClaim("resource_access") == null) {
            throw new RuntimeException("the exception is in the resource_access");
        }

        resource_access = jwt.getClaim("resource_access");

        if (resource_access.get("api-microservices-test") == null) {
            throw new RuntimeException("the exception is in the realm name");
        }

        realm = (Map<String, Object>) resource_access.get("api-microservices-test");

        roles = (Collection<String>) realm.get("roles");

        return roles.stream().map(role -> new SimpleGrantedAuthority(role)).collect(Collectors.toSet());
    }

}
