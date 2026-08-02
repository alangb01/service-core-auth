package pe.nom.charlygastelo.app.authservice.application.usecase.user;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class UpdateUserUseCase {
    private final UserRepositoryPort userRepository;

    public Mono<User> execute(String userId, User updatedUser) {

        return userRepository.findById(userId)
                .flatMap(user -> userRepository.save(updatedUser))
                .doOnSuccess(user -> log.info("[USER-UPDATE] User updated successfully. id={}", userId))
                .doOnError(e -> log.error("[USER-UPDATE] Error updating user. id={}, reason={}", userId, e.getMessage(), e));
    }
}
