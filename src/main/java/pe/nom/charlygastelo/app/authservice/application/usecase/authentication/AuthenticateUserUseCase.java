package pe.nom.charlygastelo.app.authservice.application.usecase.authentication;

import java.util.UUID;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.TokenCredential;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.JwtTokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthenticateUserUseCase {

    private final UserRepositoryPort userRepository;
    private final JwtTokenRepositoryPort tokenRepository;

    public Mono<TokenCredential> getTokenCredential(String username, String password) {

        String requestId = UUID.randomUUID().toString();
        log.info("[AUTH-SERVICE] IN → requestId={} username={}", requestId, username);

        return userRepository.findByUsername(username)
                .switchIfEmpty(Mono.defer(() -> {
                    log.warn("[AUTH-SERVICE] requestId={} AUTH-404 User not found: {}", requestId, username);
                    return Mono.error(new AuthException("AUTH-404", "User not found"));
                }))
                .flatMap(user -> validatePassword(user, password, requestId))
                .map(user -> {

                    String token = tokenRepository.generateAccessToken(user);
                    long expiration = tokenRepository.getExpirationTime();

                    log.info("[AUTH-SERVICE] requestId={} AUTH-200 Token generated for user={} expiresIn={}ms",
                            requestId, user.username(), expiration);

                    return new TokenCredential(token, "Bearer", expiration);
                })
                .doOnError(err -> {
                    log.error("[AUTH-SERVICE] requestId={} AUTH-ERROR {} → {}",
                            requestId,
                            err.getClass().getSimpleName(),
                            err.getMessage());
                });
    }


    private Mono<User> validatePassword(User user, String rawPassword, String requestId) {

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


}
