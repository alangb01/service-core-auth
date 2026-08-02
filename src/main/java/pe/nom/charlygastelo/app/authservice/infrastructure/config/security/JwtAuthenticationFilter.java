package pe.nom.charlygastelo.app.authservice.infrastructure.config.security;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;


@Slf4j
@Component
public class JwtAuthenticationFilter implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

        String requestId = UUID.randomUUID().toString();

        String userId = exchange.getRequest()
                .getHeaders()
                .getFirst("X-User-Id");

        String customerId = exchange.getRequest()
                .getHeaders()
                .getFirst("X-Customer-Id");

        String rolesHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("X-User-Roles");

        if (userId == null || rolesHeader == null || rolesHeader.isBlank()) {
            log.debug("[MS-FILTER] Missing auth headers requestId={}", requestId);
            return chain.filter(exchange);
        }

        List<String> roles = Arrays.stream(rolesHeader.split(","))
                .map(String::trim)
                .filter(role -> !role.isBlank())
                .toList();

        UserPrincipal principal = new UserPrincipal(
                userId,
                customerId,
                roles
        );

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        principal,
                        null,
                        roles.stream()
                                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                                .toList()
                );

        SecurityContextImpl securityContext =
                new SecurityContextImpl(authentication);

        return chain.filter(exchange)
                .contextWrite(
                        ReactiveSecurityContextHolder.withSecurityContext(
                                Mono.just(securityContext)
                        )
                );
    }
}