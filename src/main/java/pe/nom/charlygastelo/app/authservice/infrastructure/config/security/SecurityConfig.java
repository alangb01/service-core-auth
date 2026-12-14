package pe.nom.charlygastelo.app.authservice.infrastructure.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Configuration
@EnableWebFluxSecurity
@RequiredArgsConstructor
@Slf4j
public class SecurityConfig {

//    private final SecurityPermitPathsProperties securityPermitPathsProperties;
//    private final JwtValidationFilter jwtAuthenticationFilter;

    // INTERNAL CHAIN
    @Bean
    @Order(1)
    public SecurityWebFilterChain internalChain(ServerHttpSecurity http) {
        log.debug(" INTERNAL FILTER ");
        return http
//                .securityMatcher(ServerWebExchangeMatchers.pathMatchers("/internal/**"))

                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .authorizeExchange(ex -> ex
                        .anyExchange().permitAll()   // NO JWT del usuario
                )
                .build();
    }

    // API CHAIN
//    @Bean
//    @Order(2)
//    public SecurityWebFilterChain apiChain(ServerHttpSecurity http) {
//        log.debug(" API FILTER ");
//        return http
//                .securityMatcher(ServerWebExchangeMatchers.pathMatchers("/api/**"))
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
//                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
//                .authorizeExchange(ex -> ex
//                        .pathMatchers(securityPermitPathsProperties.getPermitPaths().toArray(String[]::new)).permitAll()
//                        .anyExchange().authenticated()
//                )
//                .addFilterAt(jwtAuthenticationFilter, SecurityWebFiltersOrder.AUTHENTICATION)
//                .build();
//    }
}