package pe.nom.charlygastelo.app.authservice.application.usecase.authentication;


import org.springframework.security.crypto.bcrypt.BCrypt;

import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.TokenServicePort;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.dto.LoginRequest;
import pe.nom.charlygastelo.app.authservice.infrastructure.in.rest.dto.LoginResponse;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class AuthenticateUserUseCase {

    private final UserRepositoryPort userRepository;
    private final TokenServicePort tokenService;

    public Mono<LoginResponse> execute(LoginRequest request) {
        return userRepository.findByUsername(request.username())
                .switchIfEmpty(Mono.error(new AuthException("AUTH-404", "User not found")))
                .flatMap(user -> validatePassword(user, request.password()))
                .map(user -> {
                    String token = tokenService.generateAccessToken(user);
                    return new LoginResponse(token, "Bearer", tokenService.getExpirationTime());
                });
    }

    private Mono<User> validatePassword(User user, String rawPassword) {
        if (!BCrypt.checkpw(rawPassword, user.passwordHash())) {
            return Mono.error(new AuthException("AUTH-401", "Invalid credentials"));
        }
        return Mono.just(user);
    }


}
