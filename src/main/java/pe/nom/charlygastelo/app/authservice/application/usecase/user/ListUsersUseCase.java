package pe.nom.charlygastelo.app.authservice.application.usecase.user;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.authservice.domain.model.User;
import pe.nom.charlygastelo.app.authservice.domain.port.UserRepositoryPort;
import reactor.core.publisher.Flux;

@Component
@RequiredArgsConstructor
@Slf4j
public class ListUsersUseCase {
    private final UserRepositoryPort userRepository;

    public Flux<User> findAll() {
        return userRepository.findAll();
    }
}
