package pe.nom.charlygastelo.app.authservice.application.usecase.user;

import java.util.List;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.exception.AuthException;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreateUserUseCase {

    private final UserRepositoryPort userRepository;

    public Mono<User> execute(String username, String rawPassword, String customerId) {
        return userRepository.findByUsername(username)
                .flatMap(u -> Mono.<User>error(new AuthException("AUTH-409", "Username already exists")))
                .switchIfEmpty(Mono.defer(() -> createUser(username, rawPassword, customerId)));
    }

    private Mono<User> createUser(String username, String rawPassword, String customerId) {
        log.info("Creating user with username: {}", username);
        String hash = BCrypt.hashpw(rawPassword, BCrypt.gensalt());
        User user = new User(null, username, hash, List.of("USER"), customerId);
        return userRepository.save(user);
    }
}
