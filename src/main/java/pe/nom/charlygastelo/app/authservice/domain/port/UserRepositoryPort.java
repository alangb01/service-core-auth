package pe.nom.charlygastelo.app.authservice.domain.port;

import pe.nom.charlygastelo.app.authservice.domain.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepositoryPort {
    Mono<User> findById(String id);

    Mono<User> findByUsername(String username);

    Mono<User> save(User user);

    Mono<Void> deleteById(String id);

    Flux<User> findAll();
}
