package pe.nom.charlygastelo.app.authservice.application.usecase.authentication;


import org.springframework.security.crypto.bcrypt.BCrypt;
import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.TokenCredential;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.JwtTokenRepositoryPort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class AuthenticateUserUseCase {

    private final UserRepositoryPort userRepository;
    private final JwtTokenRepositoryPort tokenRepository;

    public Mono<TokenCredential> getTokenCredential(String username, String password) {
        return userRepository.findByUsername(username)
                .switchIfEmpty(Mono.error(new AuthException("AUTH-404", "User not found")))
                .flatMap(user -> validatePassword(user, password))
                .map(user -> new TokenCredential(tokenRepository.generateAccessToken(user), "Bearer",
                        tokenRepository.getExpirationTime()));
    }

    private Mono<User> validatePassword(User user, String rawPassword) {
        if (!BCrypt.checkpw(rawPassword, user.passwordHash())) {
            return Mono.error(new AuthException("AUTH-401", "Invalid credentials"));
        }
        return Mono.just(user);
    }


}
