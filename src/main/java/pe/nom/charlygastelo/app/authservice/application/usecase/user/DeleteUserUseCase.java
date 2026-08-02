package pe.nom.charlygastelo.app.authservice.application.usecase.user;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class DeleteUserUseCase {
    private final UserRepositoryPort userRepository;

    public Mono<Void> execute(String userId) {

        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new RuntimeException("User not found: " + userId)))
                .flatMap(user -> userRepository.deleteById(user.id())
                        .doOnSuccess(unused -> log.info("[USER-DELETE] User deleted successfully. id={}", userId))
                );
    }

}
