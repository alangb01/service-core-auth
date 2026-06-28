package pe.nom.charlygastelo.app.authservice.domain.port;

import pe.nom.charlygastelo.app.authservice.domain.model.User;
import reactor.core.publisher.Mono;

public interface UserRepositoryPort {

    Mono<User> findByUsername(String username);

    Mono<User> save(User user);
}
