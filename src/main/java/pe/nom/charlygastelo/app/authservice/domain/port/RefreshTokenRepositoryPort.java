package pe.nom.charlygastelo.app.authservice.domain.port;

import pe.nom.charlygastelo.app.authservice.domain.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RefreshTokenRepositoryPort {
    Mono<User> findById(String id);

    Mono<User> findByToken(String username);

    Mono<User> save(User user);

    Mono<Void> deleteById(String id);

    Flux<User> findAll();
}
