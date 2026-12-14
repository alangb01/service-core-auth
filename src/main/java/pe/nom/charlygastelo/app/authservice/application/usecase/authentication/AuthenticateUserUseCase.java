package pe.nom.charlygastelo.app.authservice.application.usecase.authentication;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.TokenData;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenRepositoryPort;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthenticateUserUseCase {

    private final TokenRepositoryPort tokenRepository;

    public Mono<User> validatePassword(User user, String rawPassword, String requestId) {

        log.debug("[AUTH-SERVICE] requestId={} Validating password for user={}", requestId, user.username());

        if (!BCrypt.checkpw(rawPassword, user.passwordHash())) {
            log.warn("[AUTH-SERVICE] requestId={} AUTH-401 Invalid credentials for user={}",
                    requestId, user.username());
            return Mono.error(new AuthException("AUTH-401", "Invalid credentials"));
        }

        log.info("[AUTH-SERVICE] requestId={} Password validated for user={}",
                requestId, user.username());

        return Mono.just(user);
    }

    public Mono<TokenData> validateToken(String token) {

        log.debug("[AUTH-SERVICE] Validating token {}", token);
        if (!tokenRepository.isValid(token)) {
            return Mono.error(new AuthException("AUTH-401", "Invalid token"));
        }

        TokenData data = tokenRepository.readToken(token);

        return Mono.just(data);
    }
}
