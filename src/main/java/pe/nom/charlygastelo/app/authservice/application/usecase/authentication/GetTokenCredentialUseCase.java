package pe.nom.charlygastelo.app.authservice.application.usecase.authentication;

import java.util.UUID;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.TokenCredential;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;


@Component
@RequiredArgsConstructor
@Slf4j
public class GetTokenCredentialUseCase {

    private final UserRepositoryPort userRepository;
    private final TokenRepositoryPort tokenRepository;
    private final AuthenticateUserUseCase authenticateUserUseCase;

    public Mono<TokenCredential> execute(String username, String password) {

        String requestId = UUID.randomUUID().toString();
        log.info("[AUTH-SERVICE] IN → requestId={} username={}", requestId, username);

        return userRepository.findByUsername(username)
                .switchIfEmpty(Mono.defer(() -> {
                    log.warn("[AUTH-SERVICE] requestId={} AUTH-404 User not found: {}", requestId, username);
                    return Mono.error(new AuthException("AUTH-404", "User not found"));
                }))
                .flatMap(user -> authenticateUserUseCase.validatePassword(user, password, requestId))
                .map(user -> {

                    String token = tokenRepository.generateAccessToken(user);
                    long expiration = tokenRepository.getExpirationTime();

                    log.info("[AUTH-SERVICE] requestId={} AUTH-200 Token generated for user={} expiresIn={}ms",
                            requestId, user.username(), expiration);
                    log.debug("token {}", token);
                    return new TokenCredential(token, "Bearer", expiration);
                })
                .doOnError(err -> {
                    log.error("[AUTH-SERVICE] requestId={} AUTH-ERROR {} → {}",
                            requestId,
                            err.getClass().getSimpleName(),
                            err.getMessage());
                });
    }



}
